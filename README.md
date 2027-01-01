# Jungle Rascal

Jungle Rascal is one Sarga project. Open the repository root in the IDE and expand Storyboards. Each design or Blender owner keeps its catalogue under `src/main/storyboards/` inside its module.

Each module catalogue keeps versioned board documents with their panel media. Design references that are shared across the project live in the design module.

```text
sarga.project.json
design/
  src/main/storyboards/
    library.yaml
    architecture/
    gameplay/
    production-standards/
    rigging/
    animation/
    optimization/
    unreal-integration/
    verification/
  source-index.yaml
  source-provenance/
models/characters/hero/body/
  build.gradle.kts
  src/main/storyboards/
    library.yaml
    characters-hero-body-geometry/1.0.0/
      storyboard.yaml
      media/
materials/hero/src/main/storyboards/library.yaml
environments/encounters/egg-snatch/src/main/storyboards/library.yaml
```

[Source index](design/source-index.yaml) locates every PDF page by panel ID and owning module. Shared boards have one primary owner. The entries for their source panels list related modules where the same board defines work for multiple owners, such as a pair of directed canopy connectors. The original searchable page text is stored in each panel's `notes.caption`. The original page number, printed references, resolved panel IDs, and external links are recorded under `source`. Original Content Credentials remain in `design/source-provenance/`.

To browse an individual catalogue in standalone Sarga Presentation, run `sarga-presentation -C models/characters/hero/body view` from the repository root.

The asset modules use the installed Sarga Gradle plugin. Set `SARGA_HOME` to the SDK root and run `gradle --offline projects` to list the registered modules. The models, materials, and environments gain their build targets and target dependencies as their providers are authored.

Build the complete neutral hero from the repository root.

```sh
sarga compile models/characters/hero/assembly/src/main/sarga --output build/authoring/hero-assembly
sarga run build/authoring/hero-assembly/jungle-hero-assembly.splan
```

Open the `JR-CHR-HERO-01.blend` path printed by `sarga run`. The single Blender file contains the editable body, head and hair, clothing, and accessories under the hero root.

Storyboard panels use landscape AVIF images with full 4:4:4 color. Portrait source pages use landscape layouts that retain the illustrations, captions, tables, and design callouts. The landscape architecture diagrams keep their original arrangement. The page images omit PDF footer furniture and folios. The original source text, links, and page references are recorded in YAML. The AVIF files are stored directly in Git.
