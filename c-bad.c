int authenticate(int sockfd)
{
	char user[1024], *buffer;
	size_t size;
	int n, cmd;
	cmd = read_integer(sockfd);
	size = read_integer(sockfd);
	if (size > MAX_PACKET)
		return -1;
	return 0;
}
int main()
{
	printf("Hello, World!");
	return 0;
}
