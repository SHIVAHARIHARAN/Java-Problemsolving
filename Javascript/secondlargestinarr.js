function secondlargest(arr){
    let max=arr[0]
    let secondmax=arr[0]
    for(let i=0;i<arr.length;i++){
        if(arr[i]>max){
            secondmax=max
            max=arr[i]
        }
        else if(arr[i]>secondmax && arr[i]!=max){
            secondmax=arr[i]

        }

    
    }
    return secondmax  
}
console.log(secondlargest([1,2,3,4,5,6,7,8,9,10]))