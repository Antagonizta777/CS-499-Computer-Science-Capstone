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
    <a class="portfolio-hero__secondary" href="{{ '/artifacts/' | relative_url }}">Original and Enhanced Artifacts</a>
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
      src="{{ '/assets/images/code-review-image.jpg' | relative_url }}"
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
      src="{{ '/assets/images/software-engineering-and-design.jpg' | relative_url }}"
      alt="Illustration representing software design enhancements"
      loading="lazy"
    >
    <div class="project-card__content">
      <p class="project-card__category">Enhancement 1</p>
      <h3>Software Engineering and Design</h3>
      <p>Strengthen the Java model-service design with centralized validation, immutable contacts, and repository separation.</p>
      <p class="project-card__match" hidden>Matches selected skill</p>
      <details class="project-card__details">
        <summary>Implemented improvements</summary>
        <p>Centralized field validation, required ten ASCII digits for phones, made contacts immutable, validated updates before state changes, defined missing-ID behavior, and separated persistence behind a repository contract. The enhanced model and repository pass 39 in-memory checks.</p>
      </details>
      <ul class="project-card__stack" aria-label="Enhancement focus">
        <li class="project-card__badge project-card__badge--language">Modularity</li>
        <li class="project-card__badge project-card__badge--framework">Validation</li>
        <li class="project-card__badge project-card__badge--platform">Maintainability</li>
      </ul>
      <a class="project-card__link" href="{{ '/enhancement-one/' | relative_url }}">Review implemented enhancement 1</a>
    </div>
  </article>

  <article id="enhancement-two" class="project-card" data-project-category="enhancement" data-skills="testing data-structures">
    <img
      class="project-card__image"
      src="{{ '/assets/images/algorithms-and-testing.jpg' | relative_url }}"
      alt="Illustration representing algorithms and data structure enhancements"
      loading="lazy"
    >
    <div class="project-card__content">
      <p class="project-card__category">Enhancement 2</p>
      <h3>Algorithms and Automated Testing</h3>
      <p>Replace list-based ID lookup with a map-backed index and explain algorithmic trade-offs with repeatable checks.</p>
      <p class="project-card__match" hidden>Matches selected skill</p>
      <details class="project-card__details">
        <summary>Implemented improvements</summary>
        <p>Implemented a LinkedHashMap keyed by contact ID, preserved insertion order, and verified add, find, update, delete, duplicate, missing-ID, and snapshot behavior. The narrative documents expected complexity and explicitly distinguishes it from a measured benchmark.</p>
      </details>
      <ul class="project-card__stack" aria-label="Enhancement focus">
        <li class="project-card__badge project-card__badge--language">JUnit 5</li>
        <li class="project-card__badge project-card__badge--framework">Boundary Tests</li>
        <li class="project-card__badge project-card__badge--platform">Test Coverage</li>
      </ul>
      <a class="project-card__link" href="{{ '/enhancement-two/' | relative_url }}">Review implemented enhancement 2</a>
    </div>
  </article>

  <article id="enhancement-three" class="project-card" data-project-category="enhancement" data-skills="databases security">
    <img
      class="project-card__image"
      src="{{ '/assets/images/data-integrity-and-security.jpg' | relative_url }}"
      alt="Illustration representing database enhancements"
      loading="lazy"
    >
    <div class="project-card__content">
      <p class="project-card__category">Enhancement 3</p>
      <h3>Data Integrity and Security</h3>
      <p>Improve data handling and protection with SQLite persistence, unique identifiers, parameterized SQL, and defensive validation.</p>
      <p class="project-card__match" hidden>Matches selected skill</p>
      <details class="project-card__details">
        <summary>Implemented improvements</summary>
        <p>Added a SQLite repository behind a repository interface and verified persistence across repository instances, duplicate rejection, updates, deletion, and missing-ID behavior with JUnit 5 integration tests.</p>
      </details>
      <ul class="project-card__stack" aria-label="Enhancement focus">
        <li class="project-card__badge project-card__badge--language">Data Integrity</li>
        <li class="project-card__badge project-card__badge--framework">Security</li>
        <li class="project-card__badge project-card__badge--platform">Data Analysis</li>
      </ul>
      <a class="project-card__link" href="{{ '/enhancement-three/' | relative_url }}">Review implemented enhancement 3</a>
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
