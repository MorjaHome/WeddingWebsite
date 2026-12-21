// @ts-check
const path = require("node:path");

const mavenWrapper = process.platform === "win32" ? "backend\\mvnw.cmd" : "backend/mvnw";
// ESLint is installed in the frontend, it finds the configuration of the frontend by the location of the files
const eslint = "node frontend/node_modules/eslint/bin/eslint.js";

/**
 * Returns the commands that format and lint the staged files. They are returned from one function instead of one
 * entry per file type, so that they run one after another and never change the same file at the same time.
 *
 * @param {string[]} stagedFiles absolute paths of the staged files
 * @returns {string[]} the commands to run
 */
module.exports = (stagedFiles) => {
  const files = stagedFiles.map((file) => path.relative(process.cwd(), file).split(path.sep).join("/"));
  const javaFiles = files.filter((file) => file.endsWith(".java"));
  const frontendFiles = files.filter((file) => file.startsWith("frontend/") && /\.(ts|html)$/.test(file));
  const commands = [];

  if (javaFiles.length > 0) {
    // Without the file filter, Spotless would format all Java files and lint-staged would commit unstaged ones too
    const spotlessFiles = javaFiles.map(toSpotlessPattern).join(",");
    commands.push(`${mavenWrapper} -q -f backend/pom.xml spotless:apply "-DspotlessFiles=${spotlessFiles}"`);
  }
  if (frontendFiles.length > 0) {
    commands.push(`${eslint} --fix ${quote(frontendFiles)}`);
  }
  commands.push(`prettier --write --ignore-unknown ${quote(files)}`);

  return commands;
};

/**
 * Returns a regular expression for the file filter of Spotless, which has to match the whole absolute path. Letters
 * and digits are kept, "/" matches both "/" and "\" as separator, and every other character is escaped with "\", so
 * that it only matches itself.
 *
 * @param {string} file relative path with "/" as separator
 * @returns {string} the regular expression
 */
function toSpotlessPattern(file) {
  const escaped = file.replace(/[^A-Za-z0-9]/g, (character) => (character === "/" ? "[/\\\\]" : `\\${character}`));
  return `.*${escaped}`;
}

/**
 * Quotes the paths, so that paths with spaces are passed as one argument.
 *
 * @param {string[]} files relative paths
 * @returns {string} the quoted paths, separated by spaces
 */
function quote(files) {
  return files.map((file) => `"${file}"`).join(" ");
}
