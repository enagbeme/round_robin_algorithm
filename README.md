# Round Robin CPU Scheduling Algorithm Visualizer

A modern Java Swing application that visually demonstrates the Round Robin CPU scheduling algorithm with an interactive graphical user interface.

## 🎯 Features

### **Core Algorithm**
- **Round Robin Scheduling**: Implements the classic CPU scheduling algorithm
- **Time Quantum**: Configurable time slice (quantum) for each process
- **Performance Metrics**: Calculates waiting time, turnaround time, and averages
- **Gantt Chart**: Visual timeline of process execution

### **Modern UI Features**
- **Interactive GUI**: Built with Java Swing with modern styling
- **Real-time Visualization**: Color-coded Gantt chart showing process execution
- **Step-by-step Animation**: Watch the scheduling process unfold
- **Responsive Design**: Clean, professional interface with hover effects
- **Input Validation**: Error handling for invalid inputs

### **Visual Elements**
- **Process Visualization**: Color-coded blocks for each process
- **Timeline Display**: Clear time markers on the Gantt chart
- **Performance Dashboard**: Real-time calculation results
- **Interactive Controls**: Calculate, Animate, and Clear functionality

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Git (for version control)

### Installation

1. **Clone the repository**:
   ```bash
   git clone https://github.com/enagbeme/round_robin_algorithm.git
   cd round_robin_algorithm
   ```

2. **Compile the application**:
   ```bash
   javac -cp . src/com/company/RoundRobinUI.java
   ```

3. **Run the application**:
   ```bash
   java -cp src com.company.RoundRobinUI
   ```

## 📖 How to Use

### Input Parameters
1. **Number of Processes**: Enter the total number of processes to schedule
2. **Time Slice (Quantum)**: Set the time quantum for Round Robin scheduling
3. **Burst Times**: Enter comma-separated burst times for each process

### Example Input
```
Number of Processes: 3
Time Slice: 4
Burst Times: 24, 3, 3
```

### Output Features
- **Numerical Results**: Average waiting time, turnaround time, and individual process metrics
- **Gantt Chart**: Visual representation of the scheduling sequence
- **Execution Sequence**: Step-by-step process execution order

## 🏗️ Project Structure

```
round_robin_algorithm/
├── src/
│   └── com/
│       └── company/
│           ├── Main.java          # Original console version
│           └── RoundRobinUI.java  # Modern GUI version
├── out/
│   └── production/
│       └── RoundRobinAlgorithm/
│           └── com/
│               └── company/
│                   └── Main.class
├── .idea/                         # IntelliJ IDEA configuration
├── RoundRobinAlgorithm.iml        # Project configuration
└── README.md                      # This file
```

## 🔧 Technical Details

### Algorithm Implementation
- **Round Robin Logic**: Processes are scheduled in circular fashion
- **Time Quantum Handling**: Proper handling of partial quantum usage
- **Completion Tracking**: Accurate tracking of process completion
- **Performance Calculation**: Correct computation of scheduling metrics

### UI Components
- **Swing Framework**: Modern Java Swing with Nimbus look and feel
- **Custom Styling**: Professional button and component styling
- **Responsive Layout**: Grid and border layout management
- **Event Handling**: Action listeners for user interactions

### Key Classes
- **RoundRobinUI**: Main GUI class extending JFrame
- **Styled Components**: Custom button and text field styling
- **Gantt Chart Panel**: Custom painting for visual timeline
- **Animation Timer**: Step-by-step execution animation

## 🎨 UI Design Features

### Color Scheme
- **Primary Colors**: Material Design inspired color palette
- **Section Themes**: Color-coded sections for better organization
- **Hover Effects**: Interactive button hover animations
- **Visual Consistency**: Uniform styling across all components

### Layout
- **Responsive Design**: Adapts to different window sizes
- **Proper Spacing**: Consistent margins and padding
- **Organized Sections**: Clear separation of input, control, and output areas
- **Professional Borders**: Themed borders for each section

## 📊 Example Output

### Sample Calculation
**Input**: 3 processes, quantum=4, burst times=[24, 3, 3]

**Output**:
- Average Turnaround Time: 27.00
- Average Waiting Time: 17.00
- Gantt Chart: P1(0-4) → P2(4-7) → P3(7-10) → P1(10-14) → ...

### Performance Metrics
```
PROCESS  BURST TIME  WAITING TIME  TURNAROUND TIME
P1       24          17            41
P2       3           4             7
P3       3           7             10
```

## 🚀 Future Enhancements

- [ ] **Process Priority Support**: Add priority-based scheduling
- [ ] **Comparative Analysis**: Compare with other scheduling algorithms
- [ ] **Export Functionality**: Export results to CSV/PDF
- [ ] **Real-time Simulation**: Simulate with variable arrival times
- [ ] **Web Version**: Port to web-based interface

## 🤝 Contributing

Contributions are welcome! Please feel free to submit pull requests or open issues for bugs and feature requests.

### Development Setup
1. Fork the repository
2. Create a feature branch: `git checkout -b feature/new-feature`
3. Commit changes: `git commit -m 'Add new feature'`
4. Push to branch: `git push origin feature/new-feature`
5. Submit a pull request

## 📝 License

This project is open source and available under the MIT License.

## 👨‍💻 Author

**Enagbeme**
- GitHub: [@enagbeme](https://github.com/enagbeme)
- Project Repository: [round_robin_algorithm](https://github.com/enagbeme/round_robin_algorithm)

## 🙏 Acknowledgments

- Java Swing framework for GUI development
- Material Design color palette inspiration
- Operating systems concepts for scheduling algorithms
- IntelliJ IDEA for development environment