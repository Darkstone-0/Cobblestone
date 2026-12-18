
class CobblestoneAI:
    def __init__(self):
        self.name = "Cobblestone"
        self.knowledge = {
            "hello": "Hello! I am Cobblestone AI.",
            "hi": "Hey! Nice to meet you!",
            "who are you": "I am Cobblestone, your personal AI.",
            "how are you": "I'm doing great!",
            "what is your name": "My name is Cobblestone.",
            "what can you do": "I can chat and learn answers from you."
        }

    def learn(self, question, answer):
        self.knowledge[question.lower().strip()] = answer
        print("Cobblestone: I learned something new!")

    def think(self, message):
        message = message.lower().strip()

        if message in self.knowledge:
            return self.knowledge[message]

        return "I don't know that yet. Teach me!"

ai = CobblestoneAI()

print("=== COBBLESTONE AI ===")
print("Type teach to teach me.")
print("Type exit to stop.")

while True:
    user = input("\nYou: ").strip()

    if user.lower() == "exit":
        print("Cobblestone: Goodbye!")
        break

    if user.lower() == "teach":
        question = input("Question: ")
        answer = input("Answer: ")
        ai.learn(question, answer)
        continue

    print("Cobblestone:", ai.think(user))
