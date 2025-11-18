import io.temporal.activity.ActivityOptions;
import io.temporal.workflow.Workflow;
import java.time.Duration;

public class HelloWorkflowImpl implements HelloWorkflow {
    private final GreetingActivities activities =
        Workflow.newActivityStub(GreetingActivities.class,
            ActivityOptions.newBuilder()
                .setStartToCloseTimeout(Duration.ofSeconds(5))
                .build());

    @Override
    public String greet(String name) {
        // вызываем Activity
        return activities.composeGreeting(name);
    }
}
