# Blender authoring conventions

Author in metres at unit scale 1, with +Y forward, +X runner-right and +Z up. Use local Z = 0 for ground-contact assets and the asset sheet's explicit pivot for carried parts, branches, and other attachments. Apply rotation and scale to the editable source where safe. Keep placement transforms on the assembly instances.

Use the storyboard asset ID for the source collection and the asset's published blend basename. Under it, keep an identity Empty named `<ID>__ROOT` at the local pivot. Put editable meshes in `<ID>__GEO`, guides in `<ID>__GUIDES`, and placement Empties in `<ID>__ANCHORS`. Use a separate `<ID>__PROXY` collection for named proxy geometry where the asset requires it. Keep calibration, clearance gauges and visual references outside the published collection. Make each asset editable in its owner module and link its collection into consuming assemblies.

Keep stable material slots named by the authored surface role (for example `skin`, `cloth`, `leather`, or `path_soil`); record the native material ID bound to each slot in its owner. Geometry that will receive finished materials later can use clearly labelled review materials with the same slot assignments. Asset-specific roles and pivots take precedence over examples. Placement anchors use `A_<TYPE>_<ROUTE>_<NN>[_ROLE]` and retain `anchor_id`, `asset_id`, `route`, and `yaw_deg` independently of the Blender object name. The runtime instance identity is the chunk ID plus the anchor ID.

The calibration fixture has a 1 m cube at (0, 0, 0.50), so its bottom lies on ground. The track entry Empty `G_IN_C` is at (0, 0, 0) with identity rotation and scale. The fixture verifies conventions before production asset geometry is added.

Source panels `asset-p001`–`asset-p005` and `model-p001`–`model-p005` are indexed in `design/source-index.yaml`.
