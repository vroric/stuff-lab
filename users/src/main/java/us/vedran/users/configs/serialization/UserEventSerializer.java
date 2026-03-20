package us.vedran.users.configs.serialization;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Serializer;
import us.vedran.core.events.UserEvent;

public class UserEventSerializer implements Serializer<UserEvent> {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public byte[] serialize(String topic, UserEvent event) {
        if (event == null) return null;
        try {
            return mapper.writeValueAsBytes(event);
        } catch (JsonProcessingException e) {
            throw new SerializationException("Error serializing UserEvent", e);
        }
    }
}
