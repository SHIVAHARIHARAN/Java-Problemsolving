let multiply=(arr)=>{
    let initial=1;
    for(i=0;i<arr.length;i++){
        initial*=arr[i]
    }
    console.log(initial)
}
multiply([1,2,4,5])