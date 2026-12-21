# Change Log
All notable changes to this project will be documented in this file.
This project adheres to [Semantic Versioning](http://semver.org/).


## [0.5.2] - Unreleased
### Changed
- Replace deprecated IntelliJ APIs for file types, live templates, parser spacing, icons and localized messages.

## [0.5.1] - 2026-10-24
### Fixed
- Replace removed WriteCommandAction.Simple usages in outline insertion with the supported builder API for IntelliJ Platform 2026.2+.
- Replace the test-only write-command overload used by table formatting.

## [0.4.3] - 2026-03-18
### ADD
+ fix _underline_ in source block
### CHANGED
+ The project has been renamed to orgmode in order to publish it on the IntelliJ Marketplace and make it available to users who need it.

## [0.4.2] - 2025-06-15
### ADD
+ add ~xxx~ syntax
### CHANGED
+ fork from 0.4.0

## [0.4.0] - 2018-08-29
### Added
+ New action to insert a new outline (similar to C-RET in emacs), with a default key binding of <pre>ctrl alt meta enter</pre>
### Changed
+ Build system now based on Gradle
+ Better test code using the IntelliJ SDK infrastructure

## [0.3.1] - 2016-08-10
### Added
+ Code folding for outlines

## [0.3.0] - 2016-08-09
### Added
+ Code folding for drawers and blocks
### Changed
+ Parsing is now done using a proper BNF grammar instead of a homegrown parser

## [0.2] - 2015-02-14
### Added
+ Many new features:
  - Spellchecking support
  - Live templates
  - Commenter
  - Todo Indexing
### Changed
- Repository reorganisation with maven structure
- Better highlighting and color options

<!-- TODO older changelog? -->

[unreleased]: https://github.com/AdrieanKhisbe/org4idea/compare/v0.0.7...HEAD
[0.2]: https://github.com/AdrieanKhisbe/org4idea/compare/v0.1.0...v0.2.0
