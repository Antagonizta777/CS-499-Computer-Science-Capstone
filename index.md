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
    <a class="portfolio-hero__primary" href="#capstone-artifacts">View CS 320 work</a>
    <a class="portfolio-hero__secondary" href="https://github.com/Antagonizta777/CS-320-Software-Test-Automation-QA" target="_blank" rel="noopener">View source repository</a>
    <a class="portfolio-hero__secondary" href="{{ '/professional-self-assessment/' | relative_url }}">Professional assessment</a>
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
      <img
        src="{{ '/assets/images/professional-self-assessment.jpg' | relative_url }}"
        alt="Cristina, computer science student"
        width="48"
        height="48"
        loading="lazy"
      >
      <div>
        <strong>Professional Assessment</strong>
        <span>Skills, goals, and career readiness</span>
      </div>
    </div>
  </article>
</section>

<section id="capstone-artifacts" class="project-grid" aria-labelledby="artifacts-heading">
  <h2 id="artifacts-heading" class="section-heading">Capstone artifacts</h2>

  <article id="code-review" class="project-card">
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
      <ul class="project-card__stack" aria-label="Review focus">
        <li class="project-card__badge project-card__badge--language">Java</li>
        <li class="project-card__badge project-card__badge--framework">JUnit 5</li>
        <li class="project-card__badge project-card__badge--platform">Code Review</li>
      </ul>
      <a class="project-card__link" href="{{ '/code-review/' | relative_url }}">Read code review</a>
    </div>
  </article>

  <article id="enhancement-one" class="project-card">
    <img
      class="project-card__image"
      src="{{ '/assets/images/project-placeholder.svg' | relative_url }}"
      alt="Illustration representing software design enhancements"
      loading="lazy"
    >
    <div class="project-card__content">
      <p class="project-card__category">Enhancement 1</p>
      <h3>Software Engineering and Design</h3>
      <p>Strengthen the model-service architecture with clearer validation, maintainable operations, and consistent testable behavior.</p>
      <ul class="project-card__stack" aria-label="Enhancement focus">
        <li class="project-card__badge project-card__badge--language">Modularity</li>
        <li class="project-card__badge project-card__badge--framework">Validation</li>
        <li class="project-card__badge project-card__badge--platform">Maintainability</li>
      </ul>
      <a class="project-card__link" href="{{ '/enhancement-one/' | relative_url }}">Explore enhancement 1</a>
    </div>
  </article>

  <article id="enhancement-two" class="project-card">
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
      <ul class="project-card__stack" aria-label="Enhancement focus">
        <li class="project-card__badge project-card__badge--language">JUnit 5</li>
        <li class="project-card__badge project-card__badge--framework">Boundary Tests</li>
        <li class="project-card__badge project-card__badge--platform">Test Coverage</li>
      </ul>
      <a class="project-card__link" href="{{ '/enhancement-two/' | relative_url }}">Explore enhancement 2</a>
    </div>
  </article>

  <article id="enhancement-three" class="project-card">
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
