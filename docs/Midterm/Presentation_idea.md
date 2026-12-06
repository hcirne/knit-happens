# Presentation ideas, structure, outline

## Rationale

Style: Narrative to establish trust for the simulated client setting. The criteria become part of the argument for why the client should hire us. An evidence-based pitch to the personas for the project. We communicate why what we have done should inspire confidence in your team and product

Demo at the end to avoid switching back and forth and being flexible with time. It is most easily expanded.


## Presentation hierarchy/priority of goals
| Category        | Goal                                                                         |
| --------------- | ---------------------------------------------------------------------------- |
| **Constraints** | Pass the assessment; stay within available time and energy; demo at the end. |
| **Priority 1**  | Cover the grading criteria with appropriate emphasis on the main points.     |
| **Priority 2**  | Content quality: correctness, relevance, evidence and understandability.     |
| **Priority 3**  | Narrative, client-oriented communication and presentation style.             |
| **Priority 4**  | Visual quality of the slides.                                                |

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
| Persona               | Main interests                                                                                                      | Central question                                                                     |
| --------------------- | ------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------ |
| **Business client**   | Understanding the business need, product value, appropriate scope, reliable project management.                     | Are they building the right product, and can I trust them to deliver it?             |
| **Head of IT**        | Technology choices, architectural quality, security, testing, disciplined development processes.                    | Is this a technically sound solution with manageable risks?                          |
| **Future maintainer** | Understandable architecture, separation of concerns, code quality, documentation, ease of modification and testing. | Can I understand, maintain and extend this software without the original developers? |
| **Application user**  | Useful functionality, intuitive interactions, reliability and an enjoyable user experience.                         | Does this application help me achieve my goals?                                      |

The most important distinction is what each persona considers evidence of competence:

- **Business client:** Appropriate decisions and credible progress.
- **Head of IT:** Sound engineering decisions and their justification.
- **Maintainer:** Understandable structures and concrete implementation examples.
- **User:** A convincing demonstration of the working product.

We do not need separate content for every persona. A good architectural explanation, for example, can simultaneously address the Head of IT and the maintainer, but for different reasons.


## Proposed style

| Topic        | Reporting approach                 | Pitch-oriented approach                                                                         |
| ------------ | ---------------------------------- | ----------------------------------------------------------------------------------------------- |
| Requirements | Here are our five use cases.       | We identified and prioritized the core user needs.                                              |
| Methodology  | We use RUP and Scrum.              | Our development process allows us to respond to feedback and manage uncertainty.                |
| Architecture | We use MVC.                        | Our architecture separates responsibilities, making the software easier to maintain and extend. |
| Testing      | We wrote Cucumber tests.           | We automatically verify that the software satisfies specified user expectations.                |
| Demo         | Here are our implemented features. | Here is how our product creates value for its users.                                            |

**Implications for slide design**

Each slide should ideally combine three things:

- **Claim:** What should the audience become convinced of?
- **Evidence:** What have we actually done that supports this?
- **Relevance:** Why does it matter to the client or another persona?

This does not require more slides or a different overall structure. It primarily changes the selection and framing of content.

Sell the team's competence through the project, rather than simply sell the product or advertise its features.


## LVL1 Proposed structure

| Section                              | Core message                                          | Primary audience              |
| ------------------------------------ | ----------------------------------------------------- | ----------------------------- |
| **1. Business need**                 | Understanding: We understand what you need and what we should build. | Business client               |
| **2. Project management**            | Organizational competence: We can organize and deliver the project reliably.     | Business client, Head of IT   |
| **3. Technical ability and quality** | Technical competence: We can build maintainable, reliable software.         | Head of IT, future maintainer |
| **4. Live demonstration**            | Working result: Our approach produces a working, useful product.      | User, all others              |


## LVL2 Rough slide sequence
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

