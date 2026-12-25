---
layout: home
title: CS-499 Computer Science Capstone ePortfolio
author_profile: false
---

<section class="portfolio-hero" aria-labelledby="portfolio-heading">
  <div class="portfolio-hero__intro">
    <p class="portfolio-hero__eyebrow">Computer Science Capstone</p>
    <h2 id="portfolio-heading">Software testing and automation</h2>
    <p>
      A capstone portfolio built around CS 320 artifact development: modular Java
      services, JUnit 5 test automation, boundary validation, and secure software practices.
    </p>
  </div>
  <img
    class="portfolio-profile"
    src="{{ '/assets/images/profile.jpg' | relative_url }}"
    alt="Cristina, computer science student"
    width="120"
    height="120"
  >
  <nav class="portfolio-hero__actions" aria-label="Portfolio sections">
    <a class="portfolio-hero__primary portfolio-hero__assessment-link" href="{{ '/professional-self-assessment/' | relative_url }}">Professional Assessment</a>
    {% if site.video_narration_url != empty %}
    <a class="portfolio-hero__secondary portfolio-hero__narration" href="{{ site.video_narration_url | escape }}" target="_blank" rel="noopener">
    {% else %}
    <span class="portfolio-hero__secondary portfolio-hero__narration" aria-disabled="true">
    {% endif %}
      <svg class="portfolio-hero__youtube-icon" viewBox="0 0 24 24" aria-hidden="true" focusable="false">
        <path fill="#ff0000" d="M23.5 6.2a3 3 0 0 0-2.1-2.1C19.5 3.6 12 3.6 12 3.6s-7.5 0-9.4.5A3 3 0 0 0 .5 6.2 31 31 0 0 0 0 12a31 31 0 0 0 .5 5.8 3 3 0 0 0 2.1 2.1c1.9.5 9.4.5 9.4.5s7.5 0 9.4-.5a3 3 0 0 0 2.1-2.1A31 31 0 0 0 24 12a31 31 0 0 0-.5-5.8Z"/>
        <path fill="#fff" d="m9.6 15.6 6.2-3.6-6.2-3.6v7.2Z"/>
      </svg>
      {% if site.video_narration_url != empty %}Video narration{% else %}Video narration coming soon{% endif %}
    {% if site.video_narration_url != empty %}
    </a>
    {% else %}
    </span>
    {% endif %}
    <a class="portfolio-hero__secondary" href="https://github.com/Antagonizta777/CS-320-Software-Test-Automation-QA" target="_blank" rel="noopener">View CS 320 Repository</a>
    <a class="portfolio-hero__secondary" href="https://github.com/Antagonizta777/CS-499-Computer-Science-Capstone" target="_blank" rel="noopener">View Source Repository</a>
  </nav>
</section>

<section class="portfolio-overview" aria-label="Portfolio overview">
  <article>
    <strong>Code Review</strong>
    <span>Java service and test analysis</span>
  </article>
  <article>
    <strong>3 Enhancements</strong>
    <span>Design, testing, and data quality</span>
  </article>
  <article>
    <div class="portfolio-overview__assessment">
      <div>
        <strong>Professional Assessment</strong>
        <span>Skills, goals, and career readiness</span>
      </div>
    </div>
  </article>
</section>

<section id="capstone-artifacts" class="project-grid" aria-labelledby="artifacts-heading">
  <h2 id="artifacts-heading" class="section-heading">Capstone artifacts</h2>

  <div class="portfolio-interactions" id="portfolio-interactions" hidden>
    <fieldset class="portfolio-control-group">
      <legend>Filter projects</legend>
      <button type="button" data-category-filter="all" aria-pressed="true">All projects</button>
      <button type="button" data-category-filter="review" aria-pressed="false">Code review</button>
      <button type="button" data-category-filter="enhancement" aria-pressed="false">Enhancements</button>
    </fieldset>
    <fieldset class="portfolio-control-group">
      <legend>Explore by skill</legend>
      <button type="button" data-skill-filter="" aria-pressed="true">All skills</button>
      <button type="button" data-skill-filter="software-design" aria-pressed="false">Software design</button>
      <button type="button" data-skill-filter="testing" aria-pressed="false">Testing</button>
      <button type="button" data-skill-filter="data-structures" aria-pressed="false">Data structures</button>
      <button type="button" data-skill-filter="databases" aria-pressed="false">Databases</button>
      <button type="button" data-skill-filter="security" aria-pressed="false">Security</button>
    </fieldset>
    <p class="portfolio-interactions__status" id="project-interaction-status" aria-live="polite"></p>
  </div>

  <article id="code-review" class="project-card" data-project-category="review" data-skills="software-design testing">
    <img
      class="project-card__image"
      src="{{ '/assets/images/project-placeholder.svg' | relative_url }}"
      alt="Illustration representing a code review"
      loading="lazy"
    >
    <div class="project-card__content">
      <p class="project-card__category">Code Review</p>
      <h3>CS 320 Artifact Review</h3>
      <p>Analyze the Contact model and service architecture, its JUnit tests, and opportunities to improve reliability and maintainability.</p>
      <p class="project-card__match" hidden>Matches selected skill</p>
      <details class="project-card__details">
        <summary>Review findings</summary>
        <ul>
          <li>Phone validation checks length but not whether all characters are digits.</li>
          <li>Contact lookup and duplicate checks scan the list, and null inputs are not handled deliberately.</li>
          <li>Repeated validation rules and missing-record behavior are opportunities to improve consistency.</li>
        </ul>
      </details>
      <ul class="project-card__stack" aria-label="Review focus">
        <li class="project-card__badge project-card__badge--language">Java</li>
        <li class="project-card__badge project-card__badge--framework">JUnit 5</li>
        <li class="project-card__badge project-card__badge--platform">Code Review</li>
      </ul>
      <a class="project-card__link" href="{{ '/code-review/' | relative_url }}">Read code review</a>
    </div>
  </article>

  <article id="enhancement-one" class="project-card" data-project-category="enhancement" data-skills="software-design testing security">
    <img
      class="project-card__image"
      src="{{ '/assets/images/project-placeholder.svg' | relative_url }}"
      alt="Illustration representing software design enhancements"
      loading="lazy"
    >
    <div class="project-card__content">
      <p class="project-card__category">Enhancement 1</p>
      <h3>Software Engineering and Design</h3>
      <p>Strengthen the Java model-service design and plan a clear JavaFX interface for viewing and managing contacts.</p>
      <p class="project-card__match" hidden>Matches selected skill</p>
      <details class="project-card__details">
        <summary>Planned improvements</summary>
        <p>Centralize field validation, require ten-digit phone numbers, and define behavior for invalid inputs and missing contacts. Plan a JavaFX interface with a searchable contact table, clear add/edit forms, inline validation feedback, and delete confirmation. Keep the UI separate from the service and route changes through its existing operations.</p>
      </details>
      <ul class="project-card__stack" aria-label="Enhancement focus">
        <li class="project-card__badge project-card__badge--language">Modularity</li>
        <li class="project-card__badge project-card__badge--framework">Validation</li>
        <li class="project-card__badge project-card__badge--platform">Maintainability</li>
      </ul>
      <a class="project-card__link" href="{{ '/enhancement-one/' | relative_url }}">Explore enhancement 1</a>
    </div>
  </article>

  <article id="enhancement-two" class="project-card" data-project-category="enhancement" data-skills="testing data-structures">
    <img
      class="project-card__image"
      src="{{ '/assets/images/project-placeholder.svg' | relative_url }}"
      alt="Illustration representing algorithms and data structure enhancements"
      loading="lazy"
    >
    <div class="project-card__content">
      <p class="project-card__category">Enhancement 2</p>
      <h3>Algorithms and Automated Testing</h3>
      <p>Expand JUnit coverage with boundary cases, exception behavior, equivalence partitioning, and repeatable test automation.</p>
      <p class="project-card__match" hidden>Matches selected skill</p>
      <details class="project-card__details">
        <summary>Planned improvements</summary>
        <p>Replace list-based contact lookup with a map keyed by contact ID, preserve existing service operations, and use JUnit tests to verify add, find, update, delete, and duplicate-ID behavior.</p>
      </details>
      <ul class="project-card__stack" aria-label="Enhancement focus">
        <li class="project-card__badge project-card__badge--language">JUnit 5</li>
        <li class="project-card__badge project-card__badge--framework">Boundary Tests</li>
        <li class="project-card__badge project-card__badge--platform">Test Coverage</li>
      </ul>
      <a class="project-card__link" href="{{ '/enhancement-two/' | relative_url }}">Explore enhancement 2</a>
    </div>
  </article>

  <article id="enhancement-three" class="project-card" data-project-category="enhancement" data-skills="databases security">
    <img
      class="project-card__image"
      src="{{ '/assets/images/project-placeholder.svg' | relative_url }}"
      alt="Illustration representing database enhancements"
      loading="lazy"
    >
    <div class="project-card__content">
      <p class="project-card__category">Enhancement 3</p>
      <h3>Data Integrity and Security</h3>
      <p>Improve data handling and protection with unique identifiers, defensive validation, predictable failures, and dependency analysis.</p>
      <p class="project-card__match" hidden>Matches selected skill</p>
      <details class="project-card__details">
        <summary>Planned improvements</summary>
        <p>Separate persistence from service rules with a repository interface and database-backed implementation, then verify storage, retrieval, duplicate rejection, and persistence across application runs.</p>
      </details>
      <ul class="project-card__stack" aria-label="Enhancement focus">
        <li class="project-card__badge project-card__badge--language">Data Integrity</li>
        <li class="project-card__badge project-card__badge--framework">Security</li>
        <li class="project-card__badge project-card__badge--platform">Data Analysis</li>
      </ul>
      <a class="project-card__link" href="{{ '/enhancement-three/' | relative_url }}">Explore enhancement 3</a>
    </div>
  </article>
</section>

<section id="professional-assessment" class="portfolio-assessment">
  <img
    class="portfolio-assessment__image"
    src="{{ '/assets/images/professional-self-assessment.jpg' | relative_url }}"
    alt="Cristina, computer science student"
    width="96"
    height="96"
    loading="lazy"
  >
  <div class="portfolio-assessment__content">
    <h2>Professional Self-Assessment</h2>
    <p>
      A cohesive reflection on my computer science education, technical strengths,
      collaborative experience, and emerging career goals.
    </p>
    <a class="portfolio-hero__primary" href="{{ '/professional-self-assessment/' | relative_url }}">Read assessment</a>
  </div>
</section>
