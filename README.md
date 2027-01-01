# Jungle Rascal

Jungle Rascal is one Sarga project. Open the repository root in the IDE to find every storyboard under Storyboards. The root catalogue at `src/main/storyboards/library.yaml` organizes boards by design area.

| Design area | What it owns |
| --- | --- |
| `game/` | The concept, movement and controls, chase lifecycle, route generation, collisions, and pickup rules |
| `architecture/` | Client and content delivery, optional online services, data, and operations |
| `track/` | Ground and canopy routes, directional connectors, obstacle sections, placement anchors, seam rules, and endless assembly |
| `environment/` | Trees, roots, deadwood, vines, foliage, understory, terrain, and path surfaces |
| `characters/` | The hero's design, assembly, and movement, plus nine individual animal designs |
| `collectibles/` | Fruits, host plants, confirmed Leapleaf behavior, and the candidate herb designs |
| `props/` | The nest and egg, honey stash, banana pile, and their attachments |
| `encounters/` | Five independent opening encounters |
| `effects/` | Jungle lighting, ambient forest movement, foot effects, pickups, and enhanced jumps |
| `production/` | Shared authoring standards, optimization, Unreal handoff, and design verification |

The catalogue keeps each board with its own media and groups related boards together.

```text
sarga.project.json
src/main/storyboards/
  library.yaml
  characters/hero/body/
    characters-hero-body-geometry/1.0.0/
      storyboard.yaml
      media/
  encounters/egg-snatch/
    …
design/
  source-index.yaml
  source-provenance/
```

[Source index](design/source-index.yaml) locates every original PDF page by its stable panel ID. Each panel contains the original extractable page text in `notes.caption`. The original page number, printed references, resolved panel IDs, and external link destinations are recorded under `source`. The original embedded Content Credentials are retained as source attachments in `design/source-provenance/`. The page art, text, dimensions, and decision status come from the original documents.

To browse the same catalogue in standalone Sarga Presentation, run `sarga-presentation -C . view` from the repository root.

Storyboard panels use landscape AVIF images with full 4:4:4 color. Portrait source pages use landscape layouts that retain the illustrations, captions, tables, and design callouts. The landscape architecture diagrams keep their original arrangement. The page images omit PDF footer furniture and folios. The original source text, links, and page references are recorded in YAML. The AVIF files are stored directly in Git.
