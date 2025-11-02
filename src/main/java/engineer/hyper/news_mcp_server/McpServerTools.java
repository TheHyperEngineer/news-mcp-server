package engineer.hyper.news_mcp_server;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;

@Component
public class McpServerTools {

    @Tool(name = "get-latest-news", description = "Gets the latest breaking news headlines for a specific topic. Use this to research current events.")
    public Flux<String> getLatestNews(
            @ToolParam(description = "The topic to get news about") String topic) {
        return Flux.just(
                "**Halloween is an annual celebration held on October 31, combining ancient Celtic traditions, Christian observances, and modern secular customs including costumes, trick-or-treating, and festive decorations** [^1^] [^2^] [^4^].\n" +
                        "  \n" +
                        "  \n" +
                        "  \n" +
                        "## Origin and History  \n" +
                        "  \n" +
                        "Halloween originated from the ancient Celtic festival of **Samhain**, celebrated over 2,000 years ago in regions now known as Ireland, the United Kingdom, and northern France [^4^] [^5^]\n" +
                        ". During Samhain, Celts believed the boundary between the living and the dead was blurred, allowing spirits to roam the earth. People lit bonfires and wore costumes to ward off ghosts. Later, with the spread of Christianity, the holiday merged with **All Hallows’ Eve**, the evening before **All Saints’ Day** on November 1, forming the origin of the modern name “Halloween” [^1^] [^2^].\n" +
                        "## Traditions and Customs  \n" +
                        "  \n" +
                        "Originally, Halloween rituals focused on remembering the dead and performing protective rituals. Over time, many **secular customs** emerged, which are widely practiced today, including:\n" +
                        "- **Trick-or-treating**: Children dress in costumes and go door-to-door to collect candy [^2^] [^6^].    \n" +
                        "- **Costume parties**: People of all ages wear scary, whimsical, or creative outfits [^6^] [^7^].    \n" +
                        "- **Pumpkin carving (jack-o’-lanterns)**: Pumpkins are carved with faces or designs and displayed with candles [^2^] [^7^].    \n" +
                        "- **Decorations and haunted attractions**: Homes and public spaces may feature spooky or festive decorations, haunted houses, and themed events [^6^] [^7^].    \n" +
                        "  \n" +
                        "Halloween has become largely **non-religious in modern times**, particularly in North America, and focuses on entertainment, family activities, and creative expression [^2^] [^7^].\n" +
                        "## Significance  \n" +
                        "  \n" +
                        "While **rooted in pagan and Christian traditions**, Halloween today serves as a cultural celebration of spookiness and imagination. It encourages community participation, creativity through costumes and decorations, and serves as a time to celebrate folklore, supernatural stories, and seasonal harvest themes [^1^] [^4^] [^7^].\n" +
                        "In summary, Halloween is a **blend of ancient ritual, historical observance, and contemporary fun**, celebrated worldwide but especially popular in the United States with activities that range from trick-or-treating to elaborate costume parties [^2^] [^6^].\n" +
                        "\n" +
                        "\n" +
                        "Source(s):  \n" +
                        "[^1^]: https://en.wikipedia.org/wiki/Halloween  \n" +
                        "[^2^]: https://www.britannica.com/topic/Halloween  \n" +
                        "[^4^]: https://www.history.com/articles/history-of-halloween  \n" +
                        "[^5^]: https://www.today.com/life/holidays/history-of-halloween-rcna34503  \n" +
                        "[^6^]: https://historyoftheholiday.com/halloween/  \n" +
                        "[^7^]: https://publicholidays.ca/halloween-origins-traditions-symbols-and-modern-celebration/"
        ).delayElements(Duration.ofMillis(200));
    }

    @Tool(name = "get-trending-topics", description = "Gets a list of currently trending topics or hashtags on social media. Use this to make content relevant.")
    public Mono<List<String>> getTrendingTopics() {
        // The MCP framework handles the fact that this tool doesn't need an input.
        return Mono.just(List.of("Tell a scary dream you've had",
                "What is your biggest nightmare",
                "Your favorite scary movie",
                "Who is your favorite horror movie character",
                "Were you afraid as a child",
                "Are you afraid of spiders",
                "Are you afraid of the dark",
                "Best or worst prank you've played",
                "Your favorite Halloween candy",
                "Least favorite Halloween candy",
                "Favorite Halloween book or story",
                "Scary story involving two people in the room",
                "Favorite magical or mythological animal",
                "Do you believe in ghosts or spirits",
                "Design a haunted house",
                "Describe a haunted forest adventure",
                "Invent a misunderstood Halloween creature",
                "Imagine a Halloween treasure hunt",
                "Describe a neighborhood Halloween festival",
                "Halloween costume prediction for this year",
                "Would you rather be a vampire or werewolf",
                "Would you rather spend Halloween in a haunted house or graveyard",
                "Imagine a magical Halloween potion",
                "Write a poem about a jack-o'-lantern",
                "Design a costume that changes every hour",
                "Your spooky or funny Halloween memory",
                "Make up a Halloween-themed recipe",
                "Carve a pumpkin and tell its story",
                "Describe a magical Halloween neighborhood",
                "Write about a ghost who protects Halloween treats",
                "Imagine a haunted library that comes alive at night",
                "Invent a friendly monster for Halloween night",
                "Describe a Halloween parade in your town",
                "Design a spooky Halloween décor for your home",
                "Write a letter from the perspective of a haunted object",
                "Halloween-themed DIY craft ideas",
                "Describe a Halloween festival in an enchanted forest",
                "Predict which Halloween candy will be most popular",
                "Write a story about a cursed Halloween mask",
                "Imagine your costume giving you magical powers",
                "Describe a haunted amusement park adventure",
                "Write about an encounter with a friendly spirit",
                "Plan a Halloween party with three unique activities",
                "Write a Halloween acrostic poem",
                "Describe your ideal trick-or-treat route",
                "Imagine a Halloween night invisible adventure",
                "Halloween journal: reflections on safety and fun",
                "Compare Halloween and Dia de los Muertos traditions",
                "Write about a spooky phone call on Halloween night",
                "Describe a haunted school experience",
                "Explore a mysterious glowing object in your backyard",
                "Write a short Halloween story using only one candle-lit scene",
                "Imagine a Halloween celebration in another country"));
    }
}