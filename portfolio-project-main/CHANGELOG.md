# Changelog

All notable changes to this project will be documented in this file.

The format is based on Keep a Changelog
,
and this project adheres to Calendar Versioning
 of
the following form: YYYY.0M.0D.

Unreleased

Added

Designed and implemented full FlashcardSet component:

Added FlashcardSetKernel interface with complete OSU-style contracts

Added FlashcardSet enhanced interface with secondary operations

Added FlashcardSetSecondary abstract class implementing all secondary behaviors (nextRandom, shuffle, quiz, toString, equals, hashCode)

Added FlashcardSet1L kernel and Standard implementation with proper representation, convention, and correspondence

Added two demonstration programs:

FlashcardSetDemo1 for simple usage examples

FlashcardStudySession for interactive quiz-based study sessions

Added full JUnit test suite for both kernel and secondary method behaviors
(FlashcardSet1LTest and FlashcardSetTest)

Added detailed documentation in /doc for component brainstorming, POC, interfaces, abstract class, kernel implementation, and finishing touches

Added project-wide polish including consistent directory structure mirroring OSU CSE patterns

Changed

Updated component design to use a list-based internal representation for predictable iteration behavior

Refined contracts and parameter preconditions for clarity and correctness

Adjusted equals and hashCode implementations to follow OSU component guidelines and avoid direct representation exposure

Improved shuffle implementation to rely strictly on kernel operations and preserve component invariants

Enhanced demos for readability and clearer demonstration of component usage patterns

Updated documentation to clarify model semantics and behavior of secondary operations

Fixed

Corrected handling of random selection and quiz ordering to ensure coverage of all flashcards

Fixed issues related to incorrect JAR usage by documenting the need for runtime versions of junit-4.13.2.jar and hamcrest-core-1.3.jar instead of javadoc-only JARs

Fixed inconsistencies between abstract class expectations and kernel implementations

Removed

Removed redundant placeholder comments in early drafts of interfaces and class files

Removed outdated conceptual examples from documentation after finalizing the FlashcardSet design

Added table-based rubrics to all 6 parts of the project

Updated gitignore to exclude more files

Fixed image markdown in the interfaces document

Added

Added /bin to .gitignore, so binaries are no longer committed

Added the TODO tree extensions to extensions.json

Added the todo-tree.general.showActivityBarBadge setting to settings.json

Added the todo-tree.tree.showCountsInTree setting to settings.json

Added the VSCode PDF extension to extensions.json

Added java.debug.settings.vmArgs setting to enable assertions (i.e., -ea)

Added information about making branches to all parts of the project

Added information about how to update the CHANGELOG to every part of the
project

Added information about how to make a pull request to every part of the
project

Changed

Updated settings.json to format document on save using editor.formatOnSave
setting

Updated settings.json to exclude certain files from markdown to PDF
generation using markdown-pdf.convertOnSaveExclude setting

Updated settings.json to use latest java.cleanup.actions setting

Updated settings.json to automatically choose line endings using files.eol
setting

Updated settings.json to organize imports automatically on save using the
editor.codeActionsOnSave and source.organizeImports settings

Changed the component brainstorming assignment to ask a few clarifying
questions

Changed the component brainstorming example from Point3D to NaturalNumber
to avoid the getter/setter trend

Updated assignment feedback sections to include a link to a survey that
I'll actually review

Updated README to include step about using template repo

Updated part 3 rubric to include a hierarchy diagram

Updated part 6 rubric to account for overall polish

Fixed

Fixed issue where checkstyle paths would not work on MacOS

Removed

Removed java.saveActions.organizeImports setting from settings.json

Removed references to Point3D completely

Added

Added a list of extensions to capture the ideal student experience

Added PDFs to the .gitignore

Added the OSU checkstyle config file

Added the OSU formatter config file

Added a settings.json file to customize the student experience

Created a README at the root to explain how to use the template repo

Created initial drafts of the six portfolio assessments

Added READMEs to key folders like test and lib to explain their purpose
