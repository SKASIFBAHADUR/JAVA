package design_pattrens.prototype;

import java.util.ArrayList;
import java.util.List;

public class AgentModel {

    private final String modelName;
    private final String systemPrompt;
    private final List<String> allowedTools;

    // 1. Standard Constructor
    public AgentModel(String modelName, String systemPrompt, List<String> allowedTools) {
        if (modelName == null || modelName.isBlank() || systemPrompt == null || systemPrompt.isBlank()) {
            throw new IllegalArgumentException("Model name and system prompt are required");
        }
        this.modelName = modelName;
        this.systemPrompt = systemPrompt;
        this.allowedTools = (allowedTools == null) ? new ArrayList<>() : new ArrayList<>(allowedTools);
    }

    // 2. Deep-Copy Constructor (used by cloneTemplate)
    private AgentModel(AgentModel source) {
        this.modelName = source.modelName;
        this.systemPrompt = source.systemPrompt;
        this.allowedTools = new ArrayList<>(source.allowedTools); // <-- Brand-new list in heap!
    }

    // 3. Prototype Clone Method
    public AgentModel cloneTemplate() {
        return new AgentModel(this);
    }

    public void addTool(String tool) {
        if (tool != null && !tool.isBlank()) {
            this.allowedTools.add(tool);
        }
    }

    public List<String> getAllowedTools() {
        return List.copyOf(allowedTools);
    }
}
