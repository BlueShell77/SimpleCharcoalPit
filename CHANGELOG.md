# Changelog

All notable changes to this project are documented here. This project adheres to
[Semantic Versioning](https://semver.org/).

## [1.0.0]

Initial release.

### Added
- Charcoal pit mechanic: bury logs in non-flammable blocks and light them with
  flint and steel or a fire charge to start the pit smoldering.
- Fire spreads through a touching pile of logs from a single ignition point.
- A sealed pit vents smoke particles from its top surface while charring.
- Dynamic cook time that scales with the number of logs in the pit
  (`charringTime` + `charringTimePerLog` per extra log).
- **Charcoal Pile** result block (dug fastest with a shovel) that drops 1-2
  charcoal, boosted by Fortune.
- Uncovered burning logs burn away to nothing after `burnoutTime`.
- Craftable **Block of Charcoal** storage block (9 charcoal <-> block).
- Common config: `charringTime`, `charringTimePerLog`, `burnoutTime`,
  `requireSturdyCover`.
