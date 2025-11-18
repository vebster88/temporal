import io.temporal.client.WorkflowClient;
import io.temporal.serviceclient.WorkflowServiceStubs;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;

public class HelloWorker {
    public static void main(String[] args) {
        WorkflowServiceStubs service = WorkflowServiceStubs.newInstance();
        WorkflowClient client = WorkflowClient.newInstance(service);
        WorkerFactory factory = WorkerFactory.newInstance(client);
        Worker worker = factory.newWorker("hello-task-queue");

        // Регистрируем Workflow и Activity реализации
        worker.registerWorkflowImplementationTypes(HelloWorkflowImpl.class);
        worker.registerActivitiesImplementations(new GreetingActivitiesImpl());

        factory.start();

        HelloWorkflow workflow = client.newWorkflowStub(HelloWorkflow.class, "hello-workflow-id", "hello-task-queue");
        String result = workflow.greet("Temporal");
        System.out.println("Workflow result: " + result);

        System.exit(0);
    }
}
