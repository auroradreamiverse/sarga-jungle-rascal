# Modular track fabrication contract

The measured controls live in `models/track/terrain-shell/src/main/resources/modular-track.json`. The metric reference produced by `jungle-track-reference` exposes the canonical sockets and clearance meshes for review. Production terrain and directed variants consume the same seam contract.

- Use a 30 m centreline and 18 m nominal footprint. The entry pivot is G_IN_C at ground Z = 0. Positive X is runner-right, positive Y is forward and positive Z is up.
- Ground sockets sit at X −5, 0 and +5 m. Canopy sockets share those X coordinates and the matching entry and exit Y station and sit at grip Z = 6 m. Ground has G → G, ascent G → G+C, connected canopy G+C → G+C and descent G+C → G. Only publish the sockets that apply to the production variant.
- Preserve the 43 ordered vertices at each top and underside seam. The underside is at −0.60 m. Preserve the authored smooth grade profile and a flat longitudinal tangent at both ends. Leave compatible ends open for the adjacent shell.
- Maintain three independent 2.40 m trails measured normal to their local plan tangents. Use the authored cross-links for route changes. Keep at least 0.80 m separation away from a connection and 2.20 m normal headroom in the ground corridors.
- Match the entire exit frame to the next entry frame, including yaw and Z. Apply the 0.01 m position and 0.1° tangent tolerances to the measured join. Interior grade or grip adjustments must fall back onto the canonical seam before the next module.
- Use the later canopy placement sheet's final support-tree offsets on affected connector modules. Retain the 5.90 m minimum local grip above grade and use the 2.50 m animated ostrich envelope for occupied-canopy reviews. The nominal animal reference height remains an asset dimension.

Source panels `asset-p003`–`asset-p006`, `asset-p020`–`asset-p028`, `asset-p073`, `model-p006`–`model-p007` and `model-p015` are indexed in `design/source-index.yaml`.
