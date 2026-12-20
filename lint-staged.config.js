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
    // Spotless formats all Java files of the backend, as its file filter is hard to pass reliably on all platforms
    commands.push(`${mavenWrapper} -q -f backend/pom.xml spotless:apply`);
  }
  if (frontendFiles.length > 0) {
    commands.push(`${eslint} --fix ${quote(frontendFiles)}`);
  }
  commands.push(`prettier --write --ignore-unknown ${quote(files)}`);

  return commands;
};

/**
 * Quotes the paths, so that paths with spaces are passed as one argument.
 *
 * @param {string[]} files relative paths
 * @returns {string} the quoted paths, separated by spaces
 */
function quote(files) {
  return files.map((file) => `"${file}"`).join(" ");
}
