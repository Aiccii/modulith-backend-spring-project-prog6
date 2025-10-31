package be.kdg.backend.restaurant.domain.restaurant;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;

import java.io.IOException;
import java.util.List;

public class OpeningHoursScheduleDeserializer extends JsonDeserializer<OpeningHoursSchedule> {

    @Override
    public OpeningHoursSchedule deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        ObjectMapper mapper = (ObjectMapper) p.getCodec();
        CollectionType listType = mapper.getTypeFactory().constructCollectionType(List.class, OpeningHours.class);
        List<OpeningHours> hours = mapper.readValue(p, listType);
        return new OpeningHoursSchedule(hours);
    }
}
