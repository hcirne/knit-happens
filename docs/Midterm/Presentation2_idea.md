# Presentation ideas, structure, outline

Decision: 15min slides, 5min demo

## Rationale

Style: Narrative to establish trust for the simulated client setting. The criteria become part of the argument for why the client should hire us. An evidence-based pitch to the personas for the project. We communicate why what we have done should inspire confidence in our team and product.

Demo at the end to avoid switching back and forth and being flexible with time. It is most easily expanded.

## Presentation hierarchy/priority of goals

| Category | Goal |
|---|---|
| **Constraints** | Pass the assessment; stay within available time and energy; demo at the end. |
| **Priority 1** | Cover most of the grading criteria with appropriate emphasis on the main points. |
| **Priority 2** | Content quality like relevance, evidence, understandability, ... |
| **Priority 3** | Narrative, client-oriented communication and presentation style. |
| **Priority 4** | Visual quality of the slides. |

The priorities guide **where to invest additional effort**, not necessarily the order of work. Narrative can already help achieve priorities 1 and 2, and basic visual clarity is part of understandability.

## Preparation process goals

These are not secondary presentation goals, but requirements for how we work towards them.

- **Low cognitive strain:** Make decisions in small, manageable steps.
- **Fast iteration:** Reach a usable presentation early, then improve it selectively.
- **High-value human input:** Involve team members where their knowledge and judgment materially improve the result.
- **Effective AI delegation:** Establish clear intentions and decisions that AI can reliably translate into slides.
- **Lean process:** Avoid extensive planning and refinement unless they provide concrete value.

**Practical guiding principle: Get to sufficient, then improve what matters most.**

The process should progressively produce a usable presentation rather than attempt to design an optimal one before creating it.

One important distinction: we should establish the narrative early because it guides content selection, but defer polishing the narrative and visual appearance until the assessment coverage is secure.

## Personas inferred interests

| Persona | Main interests | Central question |
|---|---|---|
| **Business client** | Understanding the business need, product value, appropriate scope, reliable project management. | Are they building the right product, and can I trust them to deliver it? |
| **Head of IT** | Technology choices, architectural quality, security, testing, disciplined development processes. | Is this a technically sound solution with manageable risks? |
| **Future maintainer** | Understandable architecture, separation of concerns, code quality, documentation, ease of modification and testing. | Can I understand, maintain and extend this software without the original developers? |
| **Application user** | Useful functionality, intuitive interactions, reliability and an enjoyable user experience. | Does this application help me achieve my goals? |

The most important distinction is what each persona considers evidence of competence:

- **Business client:** Appropriate decisions and credible progress.
- **Head of IT:** Sound engineering decisions and their justification.
- **Maintainer:** Understandable structures and concrete implementation examples.
- **User:** A convincing demonstration of the working product.

We do not need separate content for every persona. A good architectural explanation, for example, can simultaneously address the Head of IT and the maintainer, but for different reasons.

## Proposed style

- Present our actual product, decisions, development process and results rather than reporting completed coursework.
- Let competence emerge from concrete project substance rather than generic claims about quality.
- Use the simulated client setting to guide content selection and framing.
- Prefer meaningful diagrams, screenshots and other representations over text describing them, where they communicate the content better.

Sell the team's competence through the project, rather than simply sell the product or advertise its features.

## Content conception

**Interesting and relevant project substance → Effective representation → Client relevance**

- **Substance:** What about our actual project is worth communicating?
- **Representation:** How can we make it understandable and tangible?
- **Relevance:** Why should the audience care?

Use the grading criteria to guide coverage and the personas to guide relevance. Avoid starting with generic claims and subsequently searching for supporting evidence.

Not every slide needs to make an explicit argument about our competence. Some slides primarily establish understanding or provide context.

## Abstraction levels

| Level | Purpose | Guiding question |
|---|---|---|
| **LVL1 — Overall structure** | Narrative and communicative objectives | What do we want to communicate overall? |
| **LVL2 — Content areas** | Topic and assessment coverage | What topics do we need to address? |
| **LVL3 — Content conception** | Concrete project substance and representations | What is actually worth communicating and showing? |
| **Slides** | Presentation-ready content | How do we communicate it effectively? |

LVL3 should remain lightweight and exploratory. It is not a detailed slide specification. Individual slides, their number and layout emerge from the selected content.

## LVL1 Proposed structure

| Section | Core message | Primary audience |
|---|---|---|
| **1. Business need** | Understanding: We understand what you need and what we should build. | Business client |
| **2. Project management** | Organizational competence: We can organize and deliver the project reliably. | Business client, Head of IT |
| **3. Technical ability and quality** | Technical competence: We can build maintainable, reliable software. | Head of IT, future maintainer |
| **4. Live demonstration** | Working result: Our approach produces a working, useful product. | User, all others |

## LVL2 Content areas

### Business need

- Problem and vision
- Use cases (5) and scope
- SRS: functional and non-functional requirements

### Project management

- RUP and iterative development: explain what and why, without assuming client knowledge
- Scrum sprints and project evolution (link to YouTrack)
- GitHub and YouTrack–Git–IDE integration

### Technical ability and quality

- Software architecture and MVC
- Class diagram / visual representation of code
- Architecture in action: show how it works for a specific use case
- Automated functional testing: two use cases, Cucumber, feature files, screencast

### Live demonstration

- Share → Explore → Comment
- Live, 2–3 use cases (no login, CRUD counts as one)
- Link to GitHub


## LVL3 Content conception

### Business need

Establish a mental model of the product before presenting formal requirements.

| Substance | Representation |
|---|---|
| Fragmented experience of knitters across platforms | Illustration from the knitter's perspective |
| Knit Happens as an integrated solution | Conceptual visualization connecting community, patterns and materials |
| Social foundation as the first development milestone | Overall use case diagram with highlighted semester scope |
| Concrete functional and non-functional requirements | Selected meaningful examples from the SRS |

### Project management

Make our actual team, working process and project evolution tangible.

| Substance | Representation |
|---|---|
| Team and responsibilities | Team members and roles |
| RUP and the value of iterative development | RUP visualization connected to our actual project activities |
| Project evolution and adaptability | Timeline of major development milestones, briefly including the architectural rebuild |
| Sprint planning, work organization and progress | Actual YouTrack boards, tasks and selected meaningful charts |
| Integrated development workflow | Concrete example connecting YouTrack, GitHub and IDE |

Keep the architectural rebuild as evidence of adaptability, without overemphasizing it. Select YouTrack charts based on their actual communicative value.

### Technical ability and quality

Establish a clear mental model of the system, predominantly at the structural level, supplemented by selected concrete engineering examples.

| Substance | Representation |
|---|---|
| System components, technologies and their relationships | Project-specific architecture diagram |
| MVC and separation of responsibilities | MVC regions integrated into the architectural representation |
| Internal code structure and object-oriented design | Class diagram with relevant architectural regions and relationships highlighted |
| Concrete engineering decisions | Selected examples, e.g. storage abstraction or domain encapsulation |
| Automated functional testing | Architecture with testing boundaries highlighted |
| Expected behavior and actual verification | Gherkin feature files for two use cases and testing screencast |

Prioritize structural understanding over detailed implementation walkthroughs. Reuse architectural representations where helpful. No dedicated sequence diagram is currently planned.

### Live demonstration

At the end of the presentation. Content and execution to be developed separately later.

