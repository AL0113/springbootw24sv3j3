const base = {
    get() {
        return {
            url : "http://localhost:8080/springbootw24sv3j3/",
            name: "springbootw24sv3j3",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springbootw24sv3j3/front/h5/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于springboot的微信点餐小程序 "
        } 
    }
}
export default base
