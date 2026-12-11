Target Godot 4.x (GDScript 2.0, mobile renderer, 4 GB RAM).
Do not use Godot 3 syntax (yield, export without @, onready without @).
Output strictly:
1. Scene tree (NodeName: NodeType)
2. Exact file paths
3. Smallest GDScript or .tscn diff
Flag any signal, input action, or autoload that must exist first.
