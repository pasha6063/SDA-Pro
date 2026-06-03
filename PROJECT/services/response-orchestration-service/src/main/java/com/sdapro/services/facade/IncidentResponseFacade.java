package com.sdapro.services.facade;

import com.sdapro.services.decorator.*;
import com.sdapro.services.strategy.*;
import org.springframework.stereotype.Service;
import java.util.List;

// PATTERN: Facade
// RATIONALE: Client calls ONE method. Facade hides: strategy selection,
// action creation, decorator stacking, execution, event publishing.

@Service
public class IncidentResponseFacade {

    private final AggressiveContainmentStrategy aggressive;
    private final BalancedResponseStrategy balanced;
    private final WatchAndWaitStrategy watchAndWait;

    public IncidentResponseFacade(AggressiveContainmentStrategy a,
                                   BalancedResponseStrategy b, WatchAndWaitStrategy w) {
        this.aggressive = a; this.balanced = b; this.watchAndWait = w;
    }

    // ONE simple call — hides all complexity
    public String assessAndRespond(String incidentId, String severity, String targetIp) {
        System.out.println("[PATTERN: Facade] assessAndRespond() called — incidentId: " + incidentId);

        // Internally uses Strategy pattern
        ResponseStrategy strategy = selectStrategy(severity);
        List<String> actions = strategy.determineActions(severity, "HIGH");
        System.out.println("[PATTERN: Facade] Actions determined: " + actions);

        // Internally uses Decorator pattern (stacked decorators)
        ResponseAction action    = new BlockIPAction();
        ResponseAction decorated = new ApprovalGateDecorator(new AuditLogDecorator(action));
        String result = decorated.execute(targetIp);

        System.out.println("[PATTERN: Facade] Complete. Result: " + result);
        return result;
    }

    private ResponseStrategy selectStrategy(String severity) {
        return switch (severity.toUpperCase()) {
            case "CRITICAL"          -> aggressive;
            case "HIGH", "MEDIUM"   -> balanced;
            default                  -> watchAndWait;
        };
    }
}
