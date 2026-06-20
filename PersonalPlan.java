package Coursework;

/**
 * @author Raunak Sharma
 * @version Final Submission
 */
public class PersonalPlan extends AIModel
{
    private int availableTokens;

    public PersonalPlan(String modelName, double price, int parameterCount,
                        int contextWindow, int availableTokens)
    {
        super(modelName, price, parameterCount, contextWindow);
        this.availableTokens = availableTokens;
    }

    public int getAvailableTokens()
    {
        return availableTokens;
    }

    public String purchaseTokens(int amount)
    {
        if (amount <= 0)
        {
            return "Purchase failed. Please enter a number greater than 0.";
        }
        availableTokens = availableTokens + amount;
        return "Purchase successful!"
                + "\nTokens added      : " + amount
                + "\nTokens available  : " + availableTokens;
    }

    public String usePrompt(String promptText, int outputTokens)
    {
        // Check 1 - token balance
        if (availableTokens <= 0)
        {
            return "No tokens remaining. Please purchase more tokens.";
        }

        // Check 2 - context window (uses parent calculateTotalToken)
        int totalTokens;
        try
        {
            totalTokens = calculateTotalToken(promptText, outputTokens);
        }
        catch (IllegalArgumentException e)
        {
            return "Context limit exceeded."
                    + "\n" + e.getMessage()
                    + "\nContext window : " + getContextWindow() + " tokens"
                    + "\nTry shortening your prompt.";
        }

        // Check 3 - enough tokens in balance
        if (totalTokens > availableTokens)
        {
            return "Not enough tokens."
                    + "\nTokens needed    : " + totalTokens
                    + "\nTokens available : " + availableTokens
                    + "\nPlease purchase more tokens.";
        }

        // All checks passed - deduct tokens
        availableTokens = availableTokens - totalTokens;
        return "Prompt accepted!"
                + "\nPrompt           : " + promptText
                + "\nTokens used      : " + totalTokens
                + "\nTokens remaining : " + availableTokens;
    }

    @Override
    public String display()
    {
        return baseDisplay()
                + "\nPlan Type        : Personal Plan"
                + "\nTokens Available : " + availableTokens;
    }
}