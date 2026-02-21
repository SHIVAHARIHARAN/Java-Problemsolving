function find(arr,target){
    for(let i=0;i<arr.length;i++){

        if(arr[i]==target){

            return `element ${target} found at index ${i}`
             }
       
    }
    
        return "element not found"
    
}
console.log(find([2,3,4,5],12))
