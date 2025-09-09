/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package personal.nonogram.solver.domain.operator;

import java.util.function.Consumer;

/**
 *
 * @author German Guerrero at CLEZ
 */
public interface Operable<TOp extends Operable<TOp>> {
    
    default <TRes> TRes operate(Operator<TOp, TRes> operator) {
        return operator.execute(this);
    }
    
    default void consume(Consumer<Operable<TOp>> consumer) {
        consumer.accept(this);
    }
    
    default TOp _this() {
        return (TOp) this;
    }
}
