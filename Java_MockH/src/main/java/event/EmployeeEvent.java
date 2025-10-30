package event;


import model.Employee;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class EmployeeEvent {
    private final KafkaTemplate<String, Object> kafka;

    public EmployeeEvent(KafkaTemplate<String, Object> kafka) { this.kafka = kafka; }

    public void sendEmployeeCreatedEvent(Employee employee) {
        // send to topic "employee.created" - payload could be a DTO or minimal fields
        kafka.send("employee.created", MapBuilder.of("id", employee.getId(), "email", employee.getEmail()));
    }

    // tiny helper since we didn't import extra libs
    private static class MapBuilder {
        public static java.util.Map<String,Object> of(String k, Object v, String k2, Object v2) {
            java.util.Map<String,Object> m = new java.util.HashMap<>();
            m.put(k, v); m.put(k2, v2);
            return m;
        }
    }
}

