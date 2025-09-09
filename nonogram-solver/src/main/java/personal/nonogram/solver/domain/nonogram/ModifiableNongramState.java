/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal.nonogram.solver.domain.nonogram;

import java.util.Arrays;
import personal.nonogram.solver.domain.utils.Dimension;
import personal.nonogram.solver.domain.utils.Location;

/**
 *
 * @author German Guerrero at CLEZ
 */
public class ModifiableNongramState implements NonogramState {

    private final Dimension dimension;
    private final CellState[][] state;
    
    public ModifiableNongramState(Dimension dimension) {
        this.dimension = dimension;
        this.state = new CellState[dimension.heigh()][dimension.width()];
        Arrays.stream(state).forEach(a -> Arrays.fill(a, CellState.DISABLED));
    }
    
    @Override
    public CellState get(Location l) {
        return state[l.y()][l.x()];
    }

    @Override
    public NonogramState set(Location l, CellState state) {
        this.state[l.y()][l.x()] = state;
        return this;
    }

    @Override
    public Dimension dimension() {
        return dimension;
    }
    
}
