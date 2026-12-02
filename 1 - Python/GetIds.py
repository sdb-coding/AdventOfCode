import numpy as np
import math

def findMostCount(list):
    if list.size < 4:
        return list;
    counts = {}
    for n in list:
        if n in counts:
            counts[n] += 1
        else:
            counts[n] = 1
    
    
    countList = np.array([0,0,0])
    mostValue = np.array([0,0,0])
    for n in counts:
        for index, value in enumerate(countList):
            if counts[n] > value:
                if index < 2:
                    countList[2] = countList[1]
                    mostValue[2] = mostValue[1]
                if index == 0:
                    countList[1] = countList[0]
                    mostValue[1] = mostValue[0]
                countList[index] = counts[n]
                mostValue[index] = n;
                break;
    
    return mostValue


def findLeastCount(list):
    if list.size < 4:
        return list;
    counts = {}
    for n in list:
        if n in counts:
            counts[n] += 1
        else:
            counts[n] = 1
    
    maxValue = np.iinfo(np.int64).max
    countList = np.array([maxValue, maxValue, maxValue])
    leastValue = np.array([0,0,0])
    for n in counts:
        for index, value in enumerate(countList):
            if counts[n] < value:
                if index < 2:
                    countList[2] = countList[1]
                    leastValue[2] = leastValue[1]
                if index == 0:
                    countList[1] = countList[0]
                    leastValue[1] = leastValue[0]
                countList[index] = counts[n]
                leastValue[index] = n;
                break;
    
    return leastValue


ids = np.loadtxt("ids.txt", dtype=int)
mostCounts = findMostCount(ids)
printString = ""
for n in mostCounts:
    printString += str(n) + " "
print("Most present: ", printString, "which gives: ", math.prod(mostCounts))

leastCounts = findLeastCount(ids)
printString = ""
for n in leastCounts:
    printString += str(n) + " "
print("Least present: ", printString, "which gives: ", math.prod(leastCounts))


