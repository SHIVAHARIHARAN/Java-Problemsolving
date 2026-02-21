let appending = (arr) => {
    for (let i = 0; i < arr.length; i++) {
        if (arr[i] == 0) {
            arr.splice(i, 1);  // Remove zero at index i
            arr.push(0);        // Add zero at the end
            i--;  // Move back to check new element at index i
        }
    }
    console.log(arr);
};

appending([0, 1, 0, 0, 2, 3, 4, 5]);  
