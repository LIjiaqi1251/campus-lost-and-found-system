const apiBaseUrl = process.env.VUE_APP_API_BASE_URL || "http://localhost:8080/xiaoyuansiwuzhaoling/"
const indexBaseUrl = apiBaseUrl.replace(/\/$/, "")

const base = {
    get() {
        return {
            url : apiBaseUrl,
            name: "xiaoyuansiwuzhaoling",
            // 退出到首页链接
            indexUrl: `${indexBaseUrl}/front/index.html`
        };
    },
    getProjectName(){
        return {
            projectName: "校园失物招领系统"
        }
    }
}
export default base
