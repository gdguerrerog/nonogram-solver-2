/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package personal.nonogram.solver.domain.flow;

import java.util.function.Consumer;
import lombok.RequiredArgsConstructor;

/**
 *
 * @author German Guerrero at CLEZ
 */
@RequiredArgsConstructor
public abstract class FlowConsumer<T> {
    private final Consumer<T> consumer;
    
}
