enum Direction {
    case north, south, east, west

    var opposite: Direction {
        switch self {
        case .north: return .south
        case .south: return .north
        case .east:  return .west
        case .west:  return .east
        }
    }

    func label() -> String {
        switch self {
        case .north: return "↑"
        case .south: return "↓"
        case .east:  return "→"
        case .west:  return "←"
        }
    }
}

let dir = Direction.north
let label = Direction.east.label()
