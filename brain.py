
import random

class CobblestoneAI:
    def __init__(self):
        self.name = "Cobblestone"
        self.memory = []
        self.knowledge = {
            "hello": "Hello! I am Cobblestone, your personal AI.",
            "who are you": "I am Cobblestone AI, built by my creator.",
            "how are you": "I am running perfectly!"
        }

    def learn(self, question, answer):
        self.knowledge[question.lower()] = answer
        print("Cobblestone learned something new!")

    def think(self, message):
        message = message.lower().strip()
        self.memory.append(message)

        if message in self.knowledge:
            return self.knowledge[message]

        return "I don't know that yet. Teach me!"

ai = CobblestoneAI()

print("=== COBBLESTONE AI ===")
print("Type 'exit' to stop.")
print("")

while True:
    user = input("You: ")

    if user.lower() == "exit":
        print("Cobblestone: Goodbye!")
        break

    print("Cobblestone:", ai.think(user))
  
