export async function fetchAnalytics(userId, top) {
    try {
        const response = await fetch(`http://localhost:8080/analytics?userId=${userId}&limit=${top}`)
        const data = await response.json();
        return data;
    } catch (err) {
        console.error("Error while fetching analytics: ", err)
    }
}