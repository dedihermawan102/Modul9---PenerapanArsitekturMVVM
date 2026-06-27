package id.ac.polbeng.dedihermawan.githubprofile.models

import com.google.gson.annotations.SerializedName

data class GithubUser(

	@field:SerializedName("hireable")
	val hireable: Any? = null,

	@field:SerializedName("avatar_url")
	val avatarUrl: String? = null,

	@field:SerializedName("name")
	val name: String? = null,

	@field:SerializedName("bio")
	val bio: String? = null,

	@field:SerializedName("company")
	val company: String? = null,

	@field:SerializedName("location")
	val location: Any? = null,

	@field:SerializedName("id")
	val id: Int? = null,

	@field:SerializedName("login")
	val login: String? = null,

	@field:SerializedName("blog")
	val blog: String? = null,

	@field:SerializedName("email")
	val email: Any? = null
)
