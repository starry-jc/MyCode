# Problem: towers

# Defining variables
n = int(input())
t = input()

count = 0

t_list = t.split()
t_list = list(map(int, t_list))

for i in range(len(t_list)-1):
    if i == 0 or i == (len(t_list) - 1):
        pass
    
    if t_list[i] > t_list[i-1] and t_list[i] < t_list[i+1]:
        count += 1

print(count)