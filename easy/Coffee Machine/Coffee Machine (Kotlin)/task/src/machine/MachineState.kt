package machine

sealed interface MachineState {
  data object Off: MachineState
  data object Action: MachineState
  data object Coffee: MachineState
  data class Filling(val supply: Supply): MachineState
}