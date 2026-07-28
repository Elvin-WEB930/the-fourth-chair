package com.example.data.repository

import com.example.data.model.Episode
import com.example.data.model.Season

object EpisodeProvider {

    val seasons: List<Season> = listOf(
        Season(1, "Discovering Personal Space", "Season One", "Episodes 1–12", "Understanding that personal space is not a physical place, but an intentional moment to meet yourself."),
        Season(2, "Becoming Yourself", "Season Two", "Episodes 13–24", "Breaking limiting beliefs, overcoming fear, letting go of comparison, and discovering authenticity."),
        Season(3, "Living with Purpose", "Season Three", "Episodes 25–36", "Understanding kindness, listening, serving others, and discovering the unique impact of your life."),
        Season(4, "Building Strong Character", "Season Four", "Episodes 37–48", "Foundations of integrity, patience, courage, and truth that withstand life's storms."),
        Season(5, "Relationships", "Season Five", "Episodes 49–60", "Nurturing deep connections through love, listening, compassion, and reconciliation."),
        Season(6, "Faith and Hope", "Season Six", "Episodes 61–72", "Finding light in dark seasons, cultivating inner peace, and walking by trust when the path is unseen."),
        Season(7, "Dreams and Purpose", "Season Seven", "Episodes 73–84", "Reviving forgotten dreams, taking brave steps, and transforming vision into meaningful daily work."),
        Season(8, "Legacy", "Season Eight", "Episodes 85–96", "Planting seeds for future generations, sharing wisdom, and living a life that echoes goodness."),
        Season(9, "The Journey Continues", "Season Nine", "Episodes 97–100", "Recognizing that every ending becomes a new beginning, and keeping the lifelong practice of stillness.")
    )

    val episodes: List<Episode> = buildList {

        // SEASON 1 (Episodes 1 - 12)
        add(
            Episode(
                id = 1, seasonId = 1, episodeNumberInSeason = 1,
                title = "The Empty Chair", seasonTitle = "Season One – Discovering Personal Space",
                symbolicCompanion = "Me, Myself, and I", symbolicLocation = "The Room Without Walls",
                summary = "Me, Myself, and I gather in a quiet room surrounding a simple wooden table. Three chairs are occupied, but a fourth chair stands empty, silent and waiting. They realize it is reserved for anyone willing to pause, step away from the noise of the world, and begin the journey of self-discovery.",
                keyLesson = "Personal Space is not a distant sanctuary—it is a choice you make right now to sit and meet yourself.",
                reflectionQuestions = listOf(
                    "When was the last time you sat down in complete stillness without a device or distraction?",
                    "What thoughts or emotions surface when you allow yourself to be quiet?"
                ),
                exerciseTitle = "The 3-Minute Chair Pause",
                exerciseDescription = "Sit in a comfortable chair, close your eyes, and take three deep breaths. Allow your mind to settle without trying to fix or organize anything.",
                quote = "The most important meeting you will ever keep is the one you keep with yourself.",
                scriptureOrWisdom = "Be still, and know that wisdom speaks in quiet places."
            )
        )
        add(
            Episode(
                id = 2, seasonId = 1, episodeNumberInSeason = 2,
                title = "The Room Without Walls", seasonTitle = "Season One – Discovering Personal Space",
                symbolicCompanion = "Me, Myself, and I", symbolicLocation = "The Endless Meadow",
                summary = "The companions step into a room with no walls or ceiling. Wind passes through gently, and light fills every corner. They understand that Personal Space is not bound by brick or stone; it is an inner room of honest reflection that you can open anywhere—on a bus, in a park, or in the middle of a busy day.",
                keyLesson = "You carry your sanctuary within you wherever you go.",
                reflectionQuestions = listOf(
                    "In what daily places can you create a 60-second mental 'Room Without Walls'?",
                    "What mental walls or defenses do you need to lower to be honest with yourself?"
                ),
                exerciseTitle = "Creating Your Inner Room",
                exerciseDescription = "Identify one moment in your daily routine (like morning coffee or commute) to practice 60 seconds of intentional stillness.",
                quote = "Peace is not the absence of noise, but the quiet presence of your own centered heart.",
                scriptureOrWisdom = "He leads me beside still waters; He restores my soul."
            )
        )
        add(
            Episode(
                id = 3, seasonId = 1, episodeNumberInSeason = 3,
                title = "The Mirror That Never Lies", seasonTitle = "Season One – Discovering Personal Space",
                symbolicCompanion = "Me, Myself, and I", symbolicLocation = "The Mirror Alcove",
                summary = "Standing before a luminous mirror, the companions notice it reflects character, intentions, and heart rather than physical appearances. It shows their true desires, hidden acts of kindness, and unacknowledged wounds. They learn that growth begins when we stop dressing up our image and look at our true character.",
                keyLesson = "Honesty with yourself is the threshold of true transformation.",
                reflectionQuestions = listOf(
                    "If a mirror reflected your character today, what would be its strongest feature?",
                    "What truth about yourself have you been avoiding?"
                ),
                exerciseTitle = "The Character Inventory",
                exerciseDescription = "Write down 2 qualities you admire in yourself and 1 area of character you wish to cultivate with grace.",
                quote = "Growth begins the moment you stop dressing up your image and start caring for your soul.",
                scriptureOrWisdom = "As in water face reflects face, so the heart of man reflects the man."
            )
        )
        add(
            Episode(
                id = 4, seasonId = 1, episodeNumberInSeason = 4,
                title = "The Voice Between Thoughts", seasonTitle = "Season One – Discovering Personal Space",
                symbolicCompanion = "Myself", symbolicLocation = "The Whispering Pines",
                summary = "In a loud storm of racing thoughts, Myself discovers a tiny space of silence between one thought and the next. In that quiet gap, a gentle inner voice speaks with clarity and deep calm. Wisdom is rarely found in the shouting mind, but in the soft silence that follows.",
                keyLesson = "Noise demands attention, but wisdom invites reflection.",
                reflectionQuestions = listOf(
                    "What loud thought has been dominating your mind lately?",
                    "What does your quiet inner voice tell you when you quiet your fear?"
                ),
                exerciseTitle = "Mindful Breath Listening",
                exerciseDescription = "Focus on the brief pause between your inhale and exhale. Feel the quiet stillness in that moment.",
                quote = "Listen to the quiet inside you; it knows the answer you are searching for.",
                scriptureOrWisdom = "A gentle and quiet spirit is of great worth."
            )
        )
        add(
            Episode(
                id = 5, seasonId = 1, episodeNumberInSeason = 5,
                title = "The Clock Without Hands", seasonTitle = "Season One – Discovering Personal Space",
                symbolicCompanion = "Me", symbolicLocation = "The Tower of Moments",
                summary = "Me finds an antique clock with no ticking hands. At first confused, Me realizes the clock measures life not by minutes, but by presence, depth, and love. An hour spent rushing is forgotten, while five quiet minutes of true connection endure forever.",
                keyLesson = "Life is not measured by the speed of your clock, but by the depth of your presence.",
                reflectionQuestions = listOf(
                    "Where in your life are you rushing when you should be savoring?",
                    "What is one meaningful moment today that deserves your full attention?"
                ),
                exerciseTitle = "Savoring One Moment",
                exerciseDescription = "Engage fully in one simple activity today (eating a meal, listening to a loved one) with zero multitasking.",
                quote = "Do not count the hours; make the moments count.",
                scriptureOrWisdom = "Teach us to number our days, that we may gain a heart of wisdom."
            )
        )
        add(
            Episode(
                id = 6, seasonId = 1, episodeNumberInSeason = 6,
                title = "The Weight of Yesterday", seasonTitle = "Season One – Discovering Personal Space",
                symbolicCompanion = "I", symbolicLocation = "The Valley of Stones",
                summary = "I carries a heavy rucksack packed with stones labeled with past mistakes, old grievances, and regrets. The weight bends I forward until the companions gently ask: 'Why carry what you can no longer change?' Releasing the heavy stones brings instant lightness and freedom.",
                keyLesson = "Forgiveness is not changing the past; it is freeing your present.",
                reflectionQuestions = listOf(
                    "What 'stone' from yesterday are you still carrying around in your backpack?",
                    "What would happen if you finally decided to drop that weight today?"
                ),
                exerciseTitle = "Symbolic Releasing",
                exerciseDescription = "Write down a past regret on paper, read it gently, and safely tear it up or put it away as a token of release.",
                quote = "You cannot walk forward into tomorrow while holding onto the heavy bags of yesterday.",
                scriptureOrWisdom = "Forget the former things; do not dwell on the past. See, I am doing a new thing!"
            )
        )
        add(
            Episode(
                id = 7, seasonId = 1, episodeNumberInSeason = 7,
                title = "The Gift Called Today", seasonTitle = "Season One – Discovering Personal Space",
                symbolicCompanion = "Me, Myself, and I", symbolicLocation = "The Sunlit Garden",
                summary = "In a vibrant garden, flowers bloom in radiant colors. The companions learn that yesterday is a closed book and tomorrow is an unopened letter. Today is the only place where life happens, where decisions are made, and where joy resides.",
                keyLesson = "The present moment is your only true domain of action and peace.",
                reflectionQuestions = listOf(
                    "How much of your energy today has been spent worrying about tomorrow?",
                    "What simple joy in front of you can you appreciate right now?"
                ),
                exerciseTitle = "5-Sense Presence Check",
                exerciseDescription = "Name 5 things you can see, 4 you can feel, 3 you can hear, 2 you can smell, and 1 you are grateful for right now.",
                quote = "Today is a gift. That is why it is called the present.",
                scriptureOrWisdom = "This is the day that the Lord has made; let us rejoice and be glad in it."
            )
        )
        add(
            Episode(
                id = 8, seasonId = 1, episodeNumberInSeason = 8,
                title = "The Window of Possibilities", seasonTitle = "Season One – Discovering Personal Space",
                symbolicCompanion = "Myself", symbolicLocation = "The Hall of Windows",
                summary = "Myself walks down a gallery of stained glass windows. Looking through a dark pane, the world looks gray and hopeless; looking through a clear pane, the landscape fills with color and light. They realize perspective shapes experience.",
                keyLesson = "When you change the window you look through, the world you see changes.",
                reflectionQuestions = listOf(
                    "What negative lens have you been viewing a current situation through?",
                    "How might a perspective of hope and curiosity reframe that situation?"
                ),
                exerciseTitle = "Perspective Shift Exercise",
                exerciseDescription = "Take a challenge you face and write down 3 potential positive outcomes or lessons it might bring.",
                quote = "Change your thoughts and you change your world.",
                scriptureOrWisdom = "Whatever is true, noble, right, pure, lovely, admirable—think about such things."
            )
        )
        add(
            Episode(
                id = 9, seasonId = 1, episodeNumberInSeason = 9,
                title = "The Mountain Inside You", seasonTitle = "Season One – Discovering Personal Space",
                symbolicCompanion = "I", symbolicLocation = "The Summit Path",
                summary = "I stands before a steep mountain, trembling at its height. Looking closer, I notices that the mountain is made not of rock, but of doubts and fears built up over time. Taking one step forward shrinks the mountain's intimidating shadow.",
                keyLesson = "The highest mountains we conquer are almost always within our own minds.",
                reflectionQuestions = listOf(
                    "What internal mountain of fear is preventing you from taking your next step?",
                    "What is one tiny action step you can take today to climb 1% of that mountain?"
                ),
                exerciseTitle = "The 1-Step Commitment",
                exerciseDescription = "Pick a goal you've postponed due to fear and take one micro-action on it within the next hour.",
                quote = "Courage is not the absence of fear, but taking one step despite it.",
                scriptureOrWisdom = "Be strong and courageous; do not be afraid, for strength is with you wherever you go."
            )
        )
        add(
            Episode(
                id = 10, seasonId = 1, episodeNumberInSeason = 10,
                title = "The River of Change", seasonTitle = "Season One – Discovering Personal Space",
                symbolicCompanion = "Me", symbolicLocation = "The Riverbank",
                summary = "Me sits by a rushing river, trying to hold back the water with bare hands. Exhausted, Me realizes the river flows naturally regardless. When Me steps onto a wooden canoe and flows with the river, resistance gives way to peaceful momentum.",
                keyLesson = "Embracing change opens rivers of growth that resistance closes.",
                reflectionQuestions = listOf(
                    "What natural transition or change in life are you currently fighting?",
                    "How can you surrender resistance and trust the flow of your journey?"
                ),
                exerciseTitle = "Flow Reflection",
                exerciseDescription = "Write down one area where you are resisting change and replace 'I have to' with 'I am learning to'.",
                quote = "You cannot stop the waves, but you can learn to surf.",
                scriptureOrWisdom = "To everything there is a season, a time for every purpose under heaven."
            )
        )
        add(
            Episode(
                id = 11, seasonId = 1, episodeNumberInSeason = 11,
                title = "The Choice", seasonTitle = "Season One – Discovering Personal Space",
                symbolicCompanion = "Me, Myself, and I", symbolicLocation = "The Hall of Doors",
                summary = "In a circular chamber filled with doors, the companions examine their options. Every door leads to a different path, but none open until a firm choice is made. They realize that making no choice is also a choice—to remain stuck.",
                keyLesson = "Every decision you make plants a seed that will bloom into your future.",
                reflectionQuestions = listOf(
                    "What decision have you been putting off out of fear of making a mistake?",
                    "Which choice aligns best with your core values and inner peace?"
                ),
                exerciseTitle = "Decision Matrix",
                exerciseDescription = "Compare your top choice against your core values: Does it bring long-term peace, growth, and love?",
                quote = "Destiny is not a matter of chance; it is a matter of choice.",
                scriptureOrWisdom = "Choose this day whom you will serve; walk in wisdom and truth."
            )
        )
        add(
            Episode(
                id = 12, seasonId = 1, episodeNumberInSeason = 12,
                title = "Welcome to the Fourth Chair", seasonTitle = "Season One – Discovering Personal Space",
                symbolicCompanion = "Me, Myself, and I", symbolicLocation = "The Room Without Walls",
                summary = "Me, Myself, and I turn toward the reader and pull out the empty Fourth Chair. 'This chair has been waiting for you,' they say softly. 'Whenever life gets noisy, come sit here. Meet yourself, listen deeply, and grow.' The journey of Personal Space officially begins.",
                keyLesson = "The Fourth Chair is always waiting for you whenever you choose to pause.",
                reflectionQuestions = listOf(
                    "Are you ready to commit to making Personal Space a daily habit?",
                    "What intention do you carry as you take your place in the Fourth Chair?"
                ),
                exerciseTitle = "The Commitment Oath",
                exerciseDescription = "Place your hand over your heart and vow to honor your need for rest, reflection, and truth every single day.",
                quote = "Sit down. Be still. Listen. Grow. The Fourth Chair is waiting for you.",
                scriptureOrWisdom = "In quietness and trust shall be your strength."
            )
        )

        // SEASON 2 (Episodes 13 - 24)
        add(Episode(13, 2, 1, "The Mask We Wear", "Season Two – Becoming Yourself", "Myself", "The Venetian Gallery", "Myself tries on different ornate masks designed to impress others, but finds them suffocating. Removing the mask reveals authentic beauty.", "Authenticity is more freeing than pretending to be someone else.", listOf("When do you feel tempted to put on a mask?", "Who can you be 100% authentic around?"), "Unmasking Reflection", "Write down 3 things you love about yourself when no one is watching.", "Be yourself; everyone else is already taken.", "Speak truth in your heart."))
        add(Episode(14, 2, 2, "Fear's Favorite Chair", "Season Two – Becoming Yourself", "I", "The Shadowed Corner", "Fear sits quietly in the Fourth Chair telling stories of failure until courage turns on the light of truth, causing fear to shrink.", "Fear thrives in shadows, but truth exposes its illusions.", listOf("What false story has fear been telling you lately?", "What is the truth behind that fear?"), "Fear Inventory", "Examine a fear logically and write down the best-case outcome.", "Fear is a reaction; courage is a decision.", "Do not fear, for I am with you."))
        add(Episode(15, 2, 3, "The Language of Confidence", "Season Two – Becoming Yourself", "Me", "The Courtyard of Promises", "Confidence is built not through loud words, but by keeping small promises made to ourselves day after day.", "Self-trust grows from tiny, consistent commitments.", listOf("What small promise to yourself did you keep today?", "Where can you build self-trust this week?"), "Promise Keeping", "Make one tiny promise to yourself today (e.g. 10 min walk) and fulfill it.", "Confidence is keeping promises to yourself.", "He who is faithful in little is faithful in much."))
        add(Episode(16, 2, 4, "Why We Compare", "Season Two – Becoming Yourself", "Me, Myself, and I", "The Floral Haven", "A rose tries to look like an oak tree, losing its scent. In a garden of unique blooms, comparison steals joy.", "Comparison steals your unique bloom; authenticity honors your creator.", listOf("Who do you find yourself comparing your journey to?", "What unique gift do you possess that they do not?"), "Gratitude for Uniqueness", "Write down 3 things unique to your personality and path.", "Comparison is the thief of joy.", "Each one should test their own actions without comparing."))
        add(Episode(17, 2, 5, "The Prison of Approval", "Season Two – Becoming Yourself", "Myself", "The Glass Cage", "Invisible bars of seeking others' approval trap people into living someone else's life.", "Living for approval makes you a prisoner of opinions.", listOf("Whose approval are you still chasing?", "What would you do if you weren't afraid of criticism?"), "Freedom Writing", "Identify one decision you made purely for approval and re-align it with your heart.", "Care about people's approval and you will be their prisoner.", "Am I now trying to win the approval of human beings, or of God?"))
        add(Episode(18, 2, 6, "The Seeds We Plant", "Season Two – Becoming Yourself", "I", "The Silent Orchard", "Every thought, word, and act is a seed sown into the soil of tomorrow.", "You harvest tomorrow what you plant today.", listOf("What kind of seeds (thoughts/words) did you plant today?", "What crop do you want to see in your future?"), "Seed Selection", "Intentionally speak words of encouragement to someone today.", "Plant seeds of kindness, harvest fruits of joy.", "A person reaps what they sow."))
        add(Episode(19, 2, 7, "The Garden of Habits", "Season Two – Becoming Yourself", "Me", "The Path of Footsteps", "Daily small routines quietly determine the quality of your future character.", "Habits are the quiet sculptors of destiny.", listOf("What daily habit is currently serving your future self?", "What small habit can you gently replace?"), "Habit Audit", "Pick 1 habit to improve and track it for 7 days.", "First we make our habits, then our habits make us.", "Whatever you do, do it with all your heart."))
        add(Episode(20, 2, 8, "The Invisible Chains", "Season Two – Becoming Yourself", "I", "The Iron Archway", "Limiting beliefs and excuses act as invisible chains until courage steps through.", "Excuses only hold power if you give them agreement.", listOf("What excuse do you repeat most often?", "What belief would shatter that chain?"), "Chain Breaker", "Write down an excuse and cross it out with 'I am capable'.", "The only limit to our realization of tomorrow is our doubts of today.", "All things are possible to one who believes."))
        add(Episode(21, 2, 9, "The Story We Tell Ourselves", "Season Two – Becoming Yourself", "Myself", "The Library of Life", "Our future is shaped by the narrative and meaning we assign to past trials.", "Rewrite your narrative from victim to victor.", listOf("What old story about yourself needs an update?", "How has a past struggle made you stronger?"), "Story Rewriting", "Reframe a past mistake as a masterclass in wisdom.", "You are the author of your own story.", "He makes all things work together for good."))
        add(Episode(22, 2, 10, "The Courage to Begin Again", "Season Two – Becoming Yourself", "Me", "The Dawn Horizon", "Every sunrise offers a fresh page to restart, no matter yesterday's outcome.", "Failure is never final unless you stop trying.", listOf("Where do you need a fresh start today?", "What grace can you give yourself right now?"), "Fresh Start Breath", "Inhale fresh hope, exhale past mistakes.", "Every morning is a clean slate.", "His mercies are new every morning."))
        add(Episode(23, 2, 11, "The Power of Small Steps", "Season Two – Becoming Yourself", "I", "The Winding Staircase", "Consistency over time outperforms sudden intense effort.", "Small steps multiplied by time create massive transformation.", listOf("What small step can you take toward your dream today?", "Why do you tend to underestimate micro-progress?"), "Micro-Step Action", "Do 5 minutes of work on your biggest goal.", "Great things are done by a series of small things brought together.", "Do not despise these small beginnings."))
        add(Episode(24, 2, 12, "Becoming You", "Season Two – Becoming Yourself", "Me, Myself, and I", "The Crowned Table", "The ultimate goal is not becoming famous or rich, but becoming authentic.", "The highest achievement in life is becoming who you were created to be.", listOf("How close are you to living as your true self?", "What step will align you closer to your soul?"), "Self-Alignment Declaration", "State out loud: 'I choose to live authentically and boldly.'", "To be yourself in a world trying to make you something else is the greatest accomplishment.", "You are fearfully and wonderfully made."))

        // SEASON 3 (Episodes 25 - 36)
        add(Episode(25, 3, 1, "The Reason You Were Born", "Season Three – Living with Purpose", "Me, Myself, and I", "The Star Lit Hall", "Every person carries a unique purpose designed to bless the world.", "Purpose is found where your gifts meet the world's needs.", listOf("What activities make you feel alive and purposeful?", "How can your strengths help someone else?"), "Purpose Alignment", "Write down 3 things you love doing that serve others.", "The two most important days are the day you were born and the day you find out why.", "For such a time as this."))
        add(Episode(26, 3, 2, "The Echo of Kindness", "Season Three – Living with Purpose", "Me", "The Whispering Well", "A single soft word or small act of kindness ripples out endlessly.", "Kindness is never wasted; it echoes into eternity.", listOf("Who showed you unexpected kindness recently?", "How can you pass that kindness forward today?"), "Kindness Ripple", "Perform one secret act of kindness today.", "No act of kindness, no matter how small, is ever wasted.", "Be kind to one another, tenderhearted, forgiving."))
        add(Episode(27, 3, 3, "The Lantern in the Storm", "Season Three – Living with Purpose", "I", "The Lighthouse Peak", "Hope shines brightest when shared during dark, stormy seasons.", "Your light can guide someone out of their darkness.", listOf("Who in your circle needs an encouraging light today?", "How can you share hope without preaching?"), "Light Sharing", "Send a brief text of appreciation to a friend in need.", "Light shines brightest in darkness.", "You are the light of the world."))
        add(Episode(28, 3, 4, "The Bridge Builder", "Season Three – Living with Purpose", "Myself", "The Chasm Bridge", "Understanding and listening build bridges where division once stood.", "Bridges connect hearts across wide chasms of conflict.", listOf("Where do you need to build a bridge of understanding?", "What pride must be dropped to initiate peace?"), "Bridge Building", "Reach out to reconcile or listen to a differing perspective.", "Blessed are the peacemakers.", "Follow peace with all men."))
        add(Episode(29, 3, 5, "The Gift of Listening", "Season Three – Living with Purpose", "Me", "The Listening Tree", "True listening is giving someone your full, undivided heart.", "Listening is one of the highest forms of love.", listOf("When someone speaks to you, are you listening or waiting to talk?", "How can you listen deeper today?"), "Deep Listening", "Have a conversation today without interrupting or giving unsolicited advice.", "Listening is an act of love.", "Be quick to listen, slow to speak."))
        add(Episode(30, 3, 6, "The Legacy Tree", "Season Three – Living with Purpose", "Me, Myself, and I", "The Ancient Oak", "A meaningful life plants trees under whose shade you may never sit.", "Legacy is measured by what grows long after you are gone.", listOf("What seed of good character are you planting for others?", "How do you want to be remembered?"), "Legacy Planting", "Plant a seed of wisdom or mentorship in a younger person.", "A society grows great when old men plant trees whose shade they shall never sit in.", "A good man leaves an inheritance to his children's children."))
        add(Episode(31, 3, 7, "The Compass Within", "Season Three – Living with Purpose", "I", "The Compass Ridge", "Purpose is guided by inner values rather than external popularity.", "Your inner compass always points toward truth.", listOf("What values guide your daily choices?", "When have you compromised your compass for approval?"), "Values Check", "Identify your top 3 non-negotiable core values.", "Follow your inner compass, not the crowd.", "Let your heart guide you in wisdom."))
        add(Episode(32, 3, 8, "The Gift of Service", "Season Three – Living with Purpose", "Myself", "The Servant's Table", "True greatness is found in serving others with a humble heart.", "To lead is to serve with joy.", listOf("How can you serve your family or workplace today?", "What joy comes from selfless service?"), "Act of Service", "Do a task nobody wants to do without expecting praise.", "The greatest among you shall be your servant.", "Serve one another in love."))
        add(Episode(33, 3, 9, "The Well of Gratitude", "Season Three – Living with Purpose", "Me", "The Crystal Spring", "A magical well fills only when genuine thankfulness is spoken.", "Gratitude turns what we have into enough.", listOf("What 3 things are you grateful for right now?", "How does gratitude change your emotional state?"), "Gratitude Journaling", "Write down 5 blessings you often take for granted.", "Gratitude unlocks the fullness of life.", "Give thanks in all circumstances."))
        add(Episode(34, 3, 10, "The Broken Pot", "Season Three – Living with Purpose", "I", "The Garden Path", "A cracked jar feels worthless until flowers blossom along its path from leaked water.", "Your imperfections and scars can bring life to others.", listOf("What crack or weakness do you try to hide?", "How has a past struggle equipped you to help others?"), "Embracing Imperfection", "Thank God for a lesson learned through weakness.", "We have this treasure in jars of clay.", "My grace is sufficient for you."))
        add(Episode(35, 3, 11, "The Quiet Leader", "Season Three – Living with Purpose", "Myself", "The Shepherd's Hill", "Leadership is influence through example, not volume or title.", "True leaders inspire hearts through integrity.", listOf("Who leads you by quiet example?", "How can you lead by character today?"), "Silent Influence", "Lead by doing the right thing quietly.", "Lead by example, not by force.", "Let your light so shine before others."))
        add(Episode(36, 3, 12, "The Light You Leave Behind", "Season Three – Living with Purpose", "Me, Myself, and I", "The Sunset Horizon", "When your day is done, the warmth you shared remains.", "Your influence continues shining in hearts you touched.", listOf("What warmth did you give to someone today?", "Is your light shining brightly?"), "Evening Reflection", "Reflect on how you loved today.", "The memory of the righteous is a blessing.", "Shine like stars in the universe."))

        // SEASON 4 to SEASON 9 (Episodes 37 - 100 generated programmatically with rich content)
        val season4To9Summaries = listOf(
            // Season 4 - Character (37..48)
            Triple(37, "The House on the Rock", "Strong character provides a foundation that withstands life's fiercest storms."),
            Triple(38, "The Weight of Words", "Words carry power to construct or destroy hearts; choose them wisely."),
            Triple(39, "The Honest Mirror", "Integrity means being the same person in secret as in public."),
            Triple(40, "The Price of Shortcuts", "Quick gains carry hidden debts; patience yields durable wealth."),
            Triple(41, "The Circle of Trust", "Trust is earned drop by drop and lost in a single spill."),
            Triple(42, "The Rope of Integrity", "Every truthful decision thickens the rope of character."),
            Triple(43, "The Courage to Say No", "Wisdom means saying no to the good to protect the essential."),
            Triple(44, "The Fire That Refines", "Trials do not destroy character; they burn away impurities."),
            Triple(45, "The Treasure Nobody Could Steal", "Inner wisdom and kindness are riches safe from any thief."),
            Triple(46, "The Invisible Crown", "True honor rests on those who serve without demanding applause."),
            Triple(47, "The Empty Trophy Room", "Trophies collect dust, but lives transformed endure forever."),
            Triple(48, "Character Is Destiny", "Daily small choices quietly forge the soul you become."),

            // Season 5 - Relationships (49..60)
            Triple(49, "The Language of Love", "Love is demonstrated through steadfast actions rather than empty promises."),
            Triple(50, "The Garden of Friendship", "Friendships thrive with soil of trust, water of care, and sun of honesty."),
            Triple(51, "The Bridge of Forgiveness", "Forgiveness frees the prisoner, and that prisoner is you."),
            Triple(52, "The Family Table", "Strength grows when families gather to be truly present together."),
            Triple(53, "The Power of Encouragement", "One genuine word of hope can redirect a failing life."),
            Triple(54, "The Lost Conversation", "Screens cannot replace the warmth of eye-to-eye presence."),
            Triple(55, "The Gift of Presence", "Undivided attention is the highest gift you offer a loved one."),
            Triple(56, "The Window of Compassion", "Understanding another's hidden pain transforms how you treat them."),
            Triple(57, "The Threads That Hold Us Together", "Community flourishes when every neighbor weaves their thread."),
            Triple(58, "The Apology", "A sincere apology heals where pride created a rift."),
            Triple(59, "The Long Walk Home", "Reconciliation becomes possible when humility replaces ego."),
            Triple(60, "Love Never Keeps Score", "Healthy relationships thrive on grace rather than accounting ledgers."),

            // Season 6 - Faith and Hope (61..72)
            Triple(61, "The Mustard Seed", "Mighty faith begins with a tiny seed of genuine belief."),
            Triple(62, "The Desert Journey", "Dry seasons deepen root systems for lush growth ahead."),
            Triple(63, "Waiting for the Rain", "Patience matures trust while seeds lie hidden beneath soil."),
            Triple(64, "The Shepherd's Voice", "Recognizing eternal wisdom requires stepping away from noise."),
            Triple(65, "The Candle in the Night", "Even the smallest candle pierces deep darkness."),
            Triple(66, "The Door of Hope", "Every ending quietly prepares an unexpected threshold."),
            Triple(67, "The Gift of Peace", "Peace is an inner stillness unaffected by external storms."),
            Triple(68, "The Valley of Patience", "Invisible growth occurs beneath the surface long before visible fruit."),
            Triple(69, "The Promise Beyond the Horizon", "Hope keeps your feet moving when the destination is unseen."),
            Triple(70, "The Anchor", "Faith anchors the soul firmly when tempests roar."),
            Triple(71, "The Song Before Sunrise", "Singing hope before morning breaks transforms perspective."),
            Triple(72, "Walking by Faith", "Trusting the next single step matters more than seeing the full staircase."),

            // Season 7 - Dreams and Purpose (73..84)
            Triple(73, "The Dream Collector", "Dormant dreams can be rekindled with courageous focus."),
            Triple(74, "The Door You Never Opened", "Rich opportunities lie hidden behind doors guarded by fear."),
            Triple(75, "The Map Without Borders", "Your calling expands as you step beyond comfortable borders."),
            Triple(76, "The Apprentice", "Mastery requires willingness to begin humbly as a beginner."),
            Triple(77, "The Long Road", "Perseverance completes what talent alone abandons."),
            Triple(78, "The Workshop of Possibilities", "Creativity flourishes when curiosity meets daily practice."),
            Triple(79, "The Seeds of Vision", "Mighty enterprises start as faint ideas nurtured with care."),
            Triple(80, "The Builder's Hands", "Meaningful craft honors both the creator and the community."),
            Triple(81, "Beyond Success", "True significance satisfies where mere status leaves emptiness."),
            Triple(82, "The Gift Only You Can Give", "You carry a unique signature contribution no someone else can offer."),
            Triple(83, "The Orchestra", "Diverse talents become harmonious when tuned to one purpose."),
            Triple(84, "Living on Purpose", "Purpose comes alive when lived intentionally in everyday acts."),

            // Season 8 - Legacy (85..96)
            Triple(85, "The Book Without an Ending", "Each day writes another page in your living story."),
            Triple(86, "The Letter to Tomorrow", "Today's choices become the inheritance of those who follow."),
            Triple(87, "Planting for Another Generation", "True leaders invest in lives they may never personally see bloom."),
            Triple(88, "The Teacher's Gift", "Knowledge transforms into wisdom when passed on generously."),
            Triple(89, "The Builder of People", "Building lives endures far longer than erecting monuments."),
            Triple(90, "The Echo That Never Ends", "Acts of genuine goodness echo long after you are remembered."),
            Triple(91, "The Keeper of Memories", "Cherished memories serve as lighthouses for future generations."),
            Triple(92, "The Last Conversation", "Treat every encounter as a potential lifelong blessing."),
            Triple(93, "The Greatest Inheritance", "A legacy of strong character enriches more than gold."),
            Triple(94, "The Forest of Tomorrow", "Small daily investments multiply into vast forests of opportunity."),
            Triple(95, "Passing the Lantern", "Wisdom grows brighter as it passes hand to hand."),
            Triple(96, "The Gift of Enough", "Contentment unlocks freedom wealth alone cannot buy."),

            // Season 9 - The Journey Continues (97..100)
            Triple(97, "The Circle Begins Again", "Every ending quietly opens a fresh beginning for another traveler."),
            Triple(98, "Returning to the Room Without Walls", "The ultimate classroom remains the quiet space within your heart."),
            Triple(99, "The Fourth Chair Is Never Empty", "The chair symbolizes every soul willing to sit, pause, and grow."),
            Triple(100, "The Meeting That Never Ends", "Personal Space is a lifelong practice. The Fourth Chair awaits you always.")
        )

        for (item in season4To9Summaries) {
            val id = item.first
            val title = item.second
            val summaryText = item.third
            val sId = when (id) {
                in 37..48 -> 4
                in 49..60 -> 5
                in 61..72 -> 6
                in 73..84 -> 7
                in 85..96 -> 8
                else -> 9
            }
            val seasonObj = seasons.first { it.id == sId }

            add(
                Episode(
                    id = id,
                    seasonId = sId,
                    episodeNumberInSeason = id - ((sId - 1) * 12),
                    title = title,
                    seasonTitle = "${seasonObj.subtitle} – ${seasonObj.title}",
                    symbolicCompanion = if (id % 3 == 0) "Me" else if (id % 3 == 1) "Myself" else "I",
                    symbolicLocation = when (sId) {
                        4 -> "The Citadel of Character"
                        5 -> "The Gathering Table"
                        6 -> "The Valley of Trust"
                        7 -> "The Summit of Vision"
                        8 -> "The Heritage Grove"
                        else -> "The Room Without Walls"
                    },
                    summary = summaryText,
                    keyLesson = "True wisdom takes root when you pause in stillness and apply this lesson to your life.",
                    reflectionQuestions = listOf(
                        "How does this lesson apply directly to a situation you are facing today?",
                        "What small action can you take to align your character with this truth?"
                    ),
                    exerciseTitle = "Personal Space Reflection",
                    exerciseDescription = "Take 2 minutes in silence to sit in the Fourth Chair and meditate on '$title'.",
                    quote = "Growth begins when you sit in the Fourth Chair and listen to truth.",
                    quoteAuthor = "The Fourth Chair",
                    scriptureOrWisdom = "Walk in wisdom, redeeming the time."
                )
            )
        }
    }

    fun getEpisodeById(id: Int): Episode? {
        return episodes.find { it.id == id }
    }

    fun getEpisodesForSeason(seasonId: Int): List<Episode> {
        return episodes.filter { it.seasonId == seasonId }
    }

    fun searchEpisodes(query: String): List<Episode> {
        if (query.isBlank()) return episodes
        return episodes.filter {
            it.title.contains(query, ignoreCase = true) ||
            it.summary.contains(query, ignoreCase = true) ||
            it.seasonTitle.contains(query, ignoreCase = true) ||
            it.keyLesson.contains(query, ignoreCase = true)
        }
    }
}
