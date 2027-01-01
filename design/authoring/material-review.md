# Material authoring and review

The unlit sRGB values live in `materials/pbr-foundation/src/main/resources/lookdev-palette.properties`. The hero skin and ostrich shell values come from panels `material-p018` and `material-p091`. Forest foliage, moss and earth/bark come from the inherited palette on `material-p001`. The sunlight and highlight swatches are appearance references.

| Map role | Working encoding | Purpose |
| --- | --- | --- |
| Base color | sRGB | Pigment and surface color |
| Roughness and metallic | Linear data | Dielectric roughness and material response |
| Normal | Linear tangent-space data | Neutral normal (0.5, 0.5, 1.0) |
| Occlusion and masks | Linear data | Material blending and local occlusion |
| Alpha and emission | Per authored material | Opacity and emissive accents |

Keep directional illumination, specular highlights and contact shadows separate from base color. Use unique UV0 within 0–1 for hero pieces and other unique surfaces, and keep deliberate repetitions or mirrored islands controlled by the asset storyboard. Use +Y as the longitudinal orientation reference for the track and foliage where the board specifies a flow. Use 1,024 texels per metre as a review starting point for generic surfaces (2 m at 2K for tileable or 1 m at 1K for unique surfaces). Budget 16 texels between authored islands at 2K as a starting point and verify mip behavior for each final atlas. Slot, resolution, UV and roughness values from an owning storyboard take precedence.

Compare skin, foliage, earth and shell on the same UV-mapped sphere and plane setup for each light. Both images use the same camera, AgX transform and zero exposure compensation. The neutral image uses white light. The forest image uses 5200 K direct light at 50° elevation in the +X/+Y direction with the authored ambient tint. These are Blender review references. Mobile device budgets and delivery are defined in the later game pass.
