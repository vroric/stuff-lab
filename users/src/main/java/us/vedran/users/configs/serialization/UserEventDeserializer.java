package us.vedran.users.configs.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Deserializer;
import us.vedran.core.events.UserEvent;

public class UserEventDeserializer implements Deserializer<UserEvent> {
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public UserEvent deserialize(String topic, byte[] data) {
        if (data == null) return null;
        try {
            return mapper.readValue(data, UserEvent.class);
        } catch (Exception e) {
            throw new SerializationException("Error deserializing UserEvent", e);
        }
    }
}
