package persistence;

import model.RollsHistory;
import model.Roll;
import model.Type;
import model.Rarity;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

//CREDIT TO THINGAMAJIG PROJECT EXAMPLE ON EDX
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads RollsHistory from file and returns it;
    // throws IOException if an error occurs reading data from file
    public RollsHistory read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseRollsHistory(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();
        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }
        return contentBuilder.toString();
    }

    // EFFECTS: parses RollsHistory from JSON object and returns it
    private RollsHistory parseRollsHistory(JSONObject jsonObject) {
        RollsHistory rollsHistory =  new RollsHistory();
        addRolls(rollsHistory,jsonObject);
        return rollsHistory;
    }

    // MODIFIES: rollsHistory
    // EFFECTS: parses rolls from JSON object and adds them to RollsHistory
    private void addRolls(RollsHistory rollsHistory, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("userRollList");
        for (Object json: jsonArray) {
            JSONObject nextRoll = (JSONObject) json;
            addRollInfo(rollsHistory,nextRoll);
        }
    }

    // MODIFIES: rollsHistory
    // EFFECTS: parses information from JSON object and adds it to RollsHistory
    private void addRollInfo(RollsHistory rollsHistory, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Rarity rarity = Rarity.valueOf(jsonObject.getString("rarity"));
        Type type = Type.valueOf(jsonObject.getString("type"));
        Roll roll = new Roll(name,rarity,type);
        rollsHistory.addRoll(roll);
    }


}