package com.dahorta;

import com.dahorta.cap20_flyweight.DemoFlyweight;
import com.dahorta.cap21_strategy.DemoStrategy;
import com.dahorta.cap22_observer.DemoObserver;
import com.dahorta.cap23_command.DemoCommand;
import com.dahorta.cap24_state.DemoState;
import com.dahorta.cap25_templatemethod.DemoTemplate;
import com.dahorta.cap26_chain.DemoChain;
import com.dahorta.cap27_iterator.DemoIterator;
import com.dahorta.cap28_mediator.DemoMediator;
import com.dahorta.cap29_memento.DemoMemento;
import com.dahorta.cap30_visitor.DemoVisitor;
import com.dahorta.cap31_interpreter.DemoInterpreter;
import com.dahorta.cap33_ddd_tatico.DemoDddTatico;
import com.dahorta.cap34_ddd_estrategico.DemoACL;
import com.dahorta.cap35_camadas_mvc.DemoCamadas;
import com.dahorta.cap36_monolito_modular.DemoMonolitoModular;
import com.dahorta.cap37_hexagonal.DemoHexagonal;
import com.dahorta.cap38_persistencia_orm.DemoPersistencia;

public class MainDemo {
    public static void main(String[] args) {
        System.out.println("=== Cap 20: Flyweight ===");
        DemoFlyweight.main(args);
        System.out.println("=== Cap 21: Strategy ===");
        DemoStrategy.main(args);
        System.out.println("=== Cap 22: Observer ===");
        DemoObserver.main(args);
        System.out.println("=== Cap 23: Command ===");
        DemoCommand.main(args);
        System.out.println("=== Cap 24: State ===");
        DemoState.main(args);
        System.out.println("=== Cap 25: Template Method ===");
        DemoTemplate.main(args);
        System.out.println("=== Cap 26: Chain of Responsibility ===");
        DemoChain.main(args);
        System.out.println("=== Cap 27: Iterator ===");
        DemoIterator.main(args);
        System.out.println("=== Cap 28: Mediator ===");
        DemoMediator.main(args);
        System.out.println("=== Cap 29: Memento ===");
        DemoMemento.main(args);
        System.out.println("=== Cap 30: Visitor ===");
        DemoVisitor.main(args);
        System.out.println("=== Cap 31: Interpreter ===");
        DemoInterpreter.main(args);
        System.out.println("=== Cap 33: DDD Tatico ===");
        DemoDddTatico.main(args);
        System.out.println("=== Cap 34: DDD Estrategico (ACL) ===");
        DemoACL.main(args);
        System.out.println("=== Cap 35: Camadas e MVC ===");
        DemoCamadas.main(args);
        System.out.println("=== Cap 36: Monolito Modular ===");
        DemoMonolitoModular.main(args);
        System.out.println("=== Cap 37: Arquitetura Hexagonal ===");
        DemoHexagonal.main(args);
        System.out.println("=== Cap 38: Persistencia e Mapeamento ===");
        DemoPersistencia.main(args);
    }
}
