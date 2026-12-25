# CS-499 Computer Science Capstone ePortfolio

An ePortfolio presenting a computer science capstone project through a CS-320
code review, three completed enhancement narratives, and a professional
self-assessment.

**Live portfolio:** [antagonizta777.github.io/CS-499-Computer-Science-Capstone](https://antagonizta777.github.io/CS-499-Computer-Science-Capstone/)

## Portfolio contents

- **Code review:** Analysis of the CS-320 Contact Service, its tests, and opportunities to improve reliability and maintainability.
- **Enhancement 1 — Software Engineering and Design:** Implemented centralized validation, immutable contacts, and repository separation.
- **Enhancement 2 — Algorithms and Data Structures:** Implemented a LinkedHashMap-backed contact index and documented complexity trade-offs.
- **Enhancement 3 — Database Integration:** Implemented SQLite persistence with parameterized SQL and JUnit integration tests.
- **Professional self-assessment:** Reflection on technical skills, collaboration, and career goals.

The original CS-320 source is preserved in `artifacts/original/`, and the
enhanced implementation is preserved in `artifacts/enhanced/`.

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
artifacts.md     Original/enhanced artifact library
code-review.md   CS-320 code review
enhancement-*.md Enhancement narratives
professional-self-assessment.md
                 Professional self-assessment
_config.yml      Jekyll and GitHub Pages configuration
Gemfile          Ruby build dependencies
```
