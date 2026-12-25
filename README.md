# CS-499 Computer Science Capstone ePortfolio

An ePortfolio presenting a computer science capstone project through a CS-320 code review, three enhancement plans, and a professional self-assessment.

**Live portfolio:** [antagonizta777.github.io/CS-499-Computer-Science-Capstone](https://antagonizta777.github.io/CS-499-Computer-Science-Capstone/)

## Portfolio contents

- **Code review:** Analysis of the CS-320 Contact Service, its tests, and opportunities to improve reliability and maintainability.
- **Enhancement 1 — Software Engineering and Design:** Planned improvements to validation and service behavior, plus a proposed JavaFX interface for viewing and managing contacts.
- **Enhancement 2 — Algorithms and Data Structures:** A planned map-based approach to contact lookup and automated testing.
- **Enhancement 3 — Data Integrity and Security:** Planned work on persistence, validation, and data protection.
- **Professional self-assessment:** Reflection on technical skills, collaboration, and career goals.

The enhancement pages describe planned work; they will be updated with implementation details and results as that work is completed. The CS-320 source project is maintained separately in the [CS-320 repository](https://github.com/Antagonizta777/CS-320-Software-Test-Automation-QA).

## Features

- Responsive portfolio layout with individual artifact pages.
- Project filtering by artifact category and technical skill.
- Light and dark themes, with the selected theme saved in the browser.
- Keyboard focus indicators and accessible labels for interactive controls.
- A YouTube narration link on the home page when `video_narration_url` is set in `_config.yml`.

## Built with

- Jekyll and Liquid
- Ruby and Bundler
- HTML, CSS, and vanilla JavaScript
- [Minimal Mistakes](https://mmistakes.github.io/minimal-mistakes/) remote theme
- GitHub Pages

## Run locally

Install Ruby and Bundler, then run:

```sh
bundle install
bundle exec jekyll serve
```

Open [http://127.0.0.1:4000/CS-499-Computer-Science-Capstone/](http://127.0.0.1:4000/CS-499-Computer-Science-Capstone/).

To build the site without starting the development server:

```sh
bundle exec jekyll build
```

## Repository layout

```text
_includes/       Shared head markup, styles, and theme behavior
assets/images/   Portfolio images and illustrations
index.md         Portfolio home page and artifact cards
code-review.md   CS-320 code review
enhancement-*.md Enhancement narratives
professional-self-assessment.md
                 Professional self-assessment
_config.yml      Jekyll and GitHub Pages configuration
Gemfile          Ruby build dependencies
```
