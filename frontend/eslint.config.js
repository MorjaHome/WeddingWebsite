// @ts-check
const eslint = require("@eslint/js");
const { defineConfig } = require("eslint/config");
const tseslint = require("typescript-eslint");
const angular = require("angular-eslint");
const headers = require("eslint-plugin-headers");

// Same text as the license header of the backend in backend/config/license-header.txt
const licenseHeader = [
  "Copyright (C) (year) The WeddingWebsite Contributors",
  "",
  "This file is part of WeddingWebsite.",
  "",
  "WeddingWebsite is free software: you can redistribute it and/or modify it under the terms of the",
  "GNU General Public License as published by the Free Software Foundation, either version 3 of the License,",
  "or (at your option) any later version.",
  "",
  "WeddingWebsite is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even",
  "the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU General Public",
  "License for more details.",
  "",
  "You should have received a copy of the GNU General Public License along with WeddingWebsite.",
  "If not, see <https://www.gnu.org/licenses/>.",
].join("\n");

module.exports = defineConfig([
  {
    files: ["**/*.ts"],
    extends: [
      eslint.configs.recommended,
      tseslint.configs.recommended,
      tseslint.configs.stylistic,
      angular.configs.tsRecommended,
    ],
    processor: angular.processInlineTemplates,
    plugins: { headers },
    rules: {
      "headers/header-format": [
        "error",
        {
          source: "string",
          content: licenseHeader,
          blockPrefix: "\n",
          patterns: {
            // The year the file was created, optionally extended to a range, see the code conventions
            year: { pattern: "\\d{4}(-\\d{4})?", defaultValue: String(new Date().getFullYear()) },
          },
          trailingNewlines: 2,
        },
      ],
      "@angular-eslint/directive-selector": [
        "error",
        {
          type: "attribute",
          prefix: "app",
          style: "camelCase",
        },
      ],
      "@angular-eslint/component-selector": [
        "error",
        {
          type: "element",
          prefix: "app",
          style: "kebab-case",
        },
      ],
    },
  },
  {
    files: ["**/*.html"],
    extends: [angular.configs.templateRecommended, angular.configs.templateAccessibility],
    rules: {},
  },
]);
