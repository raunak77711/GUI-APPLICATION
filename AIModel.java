package Coursework;
/**
 * AIModel is the abstract parent class for all AI subscription plans.
 * @author Raunak Sharma
 * @version Final submission
 */
public abstract class AIModel
{
    private String modelName;
    private double price;
    private int parameterCount;
    private int contextWindow;

    public AIModel(String modelName, double price, int parameterCount, int contextWindow)
    {
        this.modelName = modelName;
        this.price = price;
        this.parameterCount = parameterCount;
        this.contextWindow = contextWindow;
    }

    public String getModelName()
    { 
        return modelName;
    }
    public double getPrice()
    {
        return price;
    }
    public int getParameterCount()
    {
        return parameterCount; 
    }
    public int getContextWindow()
    {
        return contextWindow; 
    }

    public boolean calculateTokenUsage(String promptText, int outputTokens)
    {
        int inputTokens  = promptText.length() / 4;
        int systemTokens = 100;
        int totalTokens  = inputTokens + outputTokens + systemTokens;
        return totalTokens <= contextWindow;
    }

    public abstract String display();

    protected String baseDisplay()
    {
        return "Model Name     : " + modelName
             + "\nPrice (NPR/1L) : Rs. " + price
             + "\nParameters     : " + parameterCount + " Billion"
             + "\nContext Window : " + contextWindow + " tokens";
    }
    //new method
    public int calculateTotalToken(String promptText, int expectedOutputTokens) {
        // Calculate input tokens by splitting by spaces
        String[] words = promptText.split("\\s+");
        int inputTokens = words.length;

        // Calculate total tokens
        int totalTokens = inputTokens + expectedOutputTokens;

        // Check if exceeds context window
        if (totalTokens > contextWindow) {
            throw new IllegalArgumentException("Total tokens (" + totalTokens + ") exceeds context window (" + contextWindow + ")");
        }

        return totalTokens;
    }
    public abstract String usePrompt(String promptText, int outputTokens);
}