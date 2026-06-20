package Coursework;

/**
 * ProPlan is a child class of AIModel for teams.
 * @author Raunak Sharma
 * @version Final Submission
 */
public class ProPlan extends AIModel
{
    private int availableSlots;

    public ProPlan(String modelName, double price, int parameterCount,
                   int contextWindow, int availableSlots)
    {
        super(modelName, price, parameterCount, contextWindow);
        this.availableSlots = availableSlots;
    }

    public int getAvailableSlots()
    {
        return availableSlots;
    }

    public String addTeamMember(String memberName)
    {
        if (availableSlots <= 0)
        {
            return "No slots available. Please upgrade your plan to add more members.";
        }
        availableSlots = availableSlots - 1;
        return "Team member added!"
                + "\nMember name     : " + memberName
                + "\nSlots remaining : " + availableSlots;
    }

    public String removeTeamMember(String memberName)
    {
        availableSlots = availableSlots + 1;
        return "Team member removed!"
                + "\nMember name     : " + memberName
                + "\nSlots available : " + availableSlots;
    }

    public String usePrompt(String promptText, int outputTokens)
    {
        // Check context window using parent calculateTotalToken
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

        // No token deduction for Pro Plan
        return "Prompt accepted! (Pro Plan - unlimited tokens)"
                + "\nPrompt       : " + promptText
                + "\nTokens used  : " + totalTokens;
    }

    @Override
    public String display()
    {
        return baseDisplay()
                + "\nPlan Type      : Pro Plan"
                + "\nAvailable Slots: " + availableSlots + " people";
    }
}