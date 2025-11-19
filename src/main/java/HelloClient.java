import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.serviceclient.WorkflowServiceStubs;

public class HelloClient {
    public static void main(String[] args) {
        WorkflowServiceStubs service = WorkflowServiceStubs.newInstance();
        WorkflowClient client = WorkflowClient.newInstance(service);

        WorkflowOptions options = WorkflowOptions.newBuilder()
                .setTaskQueue("hello-task-queue")
                .setWorkflowId("hello-workflow-id")
                .build();
        HelloWorkflow workflow = client.newWorkflowStub(HelloWorkflow.class, options);
        String result = workflow.greet("Temporal and OMS team");
        System.out.println("Workflow result: " + result);

        System.exit(0);
    }
}

