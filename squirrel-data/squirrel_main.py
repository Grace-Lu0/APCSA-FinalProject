import requests
import matplotlib.pyplot as plt

response = requests.get("https://data.cityofnewyork.us/resource/vfnx-vebw.json")


data = response.json()
dates = [item["date"] for item in data]


split_dates = []
for date in dates:
  split_date = int(date[2:4])
  split_dates.append(split_date)
max_value = max(split_dates)
min_value = min(split_dates)
print(f"Census counting ranged from 10/{min_value}/2018 to 10/{max_value}/2018.")
date_range = []
for i in range(6, 21):
  if i < 10:
    date_range.append(f"100{i}2018")
  else:
    date_range.append(f"10{i}2018")
count_dates = {}
for date in date_range:
  num = dates.count(date)
  count_dates[date] = num

print(count_dates)
x = date_range
y = [value for key, value in count_dates.items()]
plt.scatter(x, y)
plt.show()
plt.savefig("squirrelsaday.png")

shift = [item["shift"] for item in data]
am = 0
pm = 0
for i in shift:
  if i == "AM":
    am += 1
  elif i == "PM":
    pm += 1

print(f"Squirrels found in AM: {am}")
print(f"Squirrels found in PM: {pm}")
print("Squirrels are found more in the PM shift. This may be due to many sources saying that squirrels are Crepuscular. Meaning that they are more active during the hours of sunrise and sunset.")

approaches = [item["approaches"] for item in data]
indifferent = [item["indifferent"] for item in data]
runs_from = [item["runs_from"] for item in data]
approach_action = 0
indifferent_action = 0
runs_action = 0
for i in approaches:
  if i == True:
    approach_action  += 1

for i in indifferent:
  if i == True:
    indifferent_action += 1

for i in runs_from:
  if i == True:
    runs_action += 1

print(f"Squirrels that were indifferent to volunteer: {indifferent_action}")
print(f"Squirrels that ran from volunteer: {runs_action}")
print(f"Squirrels that approached the volunteer: {approach_action}")

print("A surprising majority of squirrels who were indifferent to the volunteer. This is probably due to the actions of the volunteer. The data has not stated whether or not the volunteer approached the squirrel, this could affect the understanding of this section of the data. Not surprising that the 2nd place majority is running away from the volunteer. Squirrels are, after all, wild animals.")


# plt.scatter(x, y)
# plt.xlabel('dates')
# plt.ylabel('how many times squirrel spotted')
# plt.show()
# plt.savefig("squirrel-data.png")



actions = ["running","chasing","climbing","eating","foraging","kuks","quaas","moans","tail_flags",
"tail_twitches",
"approaches",
"indifferent",
"runs_from"]
action_count = 0
for squirrel in data:
  for action in actions:
    if squirrel[action] == True:
      action_count += 1

squirrels = len(data)

average_amount = action_count/squirrels
print(f"Average amount of actions for each squirrel is {average_amount}")