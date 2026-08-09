namespace tradex_logging_service.Models
{
    public class LogRequest
    {
        public string Level { get; set; } = "";
        public string Message { get; set; } = "";
        public string Service { get; set; } = "";
    }
}