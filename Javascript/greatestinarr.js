function greatest(){
    let arr=[1,2,0,3,4]
    let max=arr[0]
    for(i=0;i<arr.length;i++){
        if(arr[i]>max)
        {
            max=arr[i]

        }
        
    }
    return max;
}
console.log(greatest())