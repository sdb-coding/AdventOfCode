function solveMultipleLinesTest() {
  let lines = loadInput();
  let totalChars = 0;
  for (const key of lines)
  {
    let shortest = calculateShortesInput(key);
    if (!shortest)
    {
      console.log(`Got false from: ${key}`);
    }
    totalChars += shortest.length;
  }
  console.log(`${totalChars}`);
}
function solveSingleLineTest()
{
  let lines = loadInput();
  let testString = removeLines(lines);
  let shortest = calculateShortesInput(testString);
  if (!shortest)
    console.log(`FAILED: ${shortest} ${shortest.length}`);
  else
    console.log(`Shortest combined line: ${shortest} ${shortest.length}`);
}

function loadInput()
{
  const fs = require('fs');

  // Read the entire file into a single string
  const rawData = fs.readFileSync('input.txt', 'utf8');
  const lines = rawData.trim().split(/\r?\n/);
  return lines;
}
function removeLines(input)
{
  let combinedString = '';
  for(const line of input)
  {
    combinedString += line;
  }
  return combinedString;
}
function calculateShortesInput(input)
{
  for (let len = 1; len <= input.length; len++) 
  {
    const currentSolver = new Array(len).fill(null);
    let isValid = true;
    for (let i = 0; i < input.length; i++) 
    {
      const char = input[i];
      if (char === '?') continue;

      const currentPos = i % len;
      if (currentSolver[currentPos] === null) 
      {
        currentSolver[currentPos] = char;
      } else if (currentSolver[currentPos] !== char) 
      {
        isValid = false;
        break;
      }
    }
    if (isValid) 
    {
      return currentSolver.map(c => c ?? 'r').join('');
    }
  }
  return false;
}
function solveTest()
{
  const dict = {
    "rgbrgbrgbr": 3, //rgb
    "?rv": 2, //vr
    "o??v???y": 5, //o*yv*
    "??bg?v??": 4, //*vbg
    "??b?????": 1, //b
    "???": 1 //*
  };  
  const solves = [
    "rgb",
    "vr",
    "obyvb",
    "bvbg",
    "b",
    "b"
  ];
  var index = 0;
  for (const [key, value] of Object.entries(dict)) {
    let shortest = calculateShortesInput(key);
    //console.log(`${shortest}: ${value}`);
    console.log(`${shortest.length != solves[index]}: ${shortest} vs ${solves[index]}`);
    index++;
  }
}
function testSolution(input, solver)
{
  let index = 0;
  for (const key of input)
  {
    const solverChar = solver[index % solver.length];
    if (key !== '?' && solverChar !== key)
    {
      return false;
    }
    index++;
  }
  return true;
}

//solveMultipleLinesTest();
solveSingleLineTest();
//solveTest();