package com.muslima.myapp.room_db

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.muslima.myapp.databinding.UserItemBinding

class UserAdapter(private val listener: UserClickListener) :
    ListAdapter<User, UserAdapter.UserViewHolder>(comparator) {
    interface UserClickListener {
        fun userEditListener(user: User)
        fun userRemoveListener(user: User)
        fun userListener(user: User)
    }

    class UserViewHolder(val binding: UserItemBinding) : RecyclerView.ViewHolder(binding.root)
    companion object {
        val comparator = object : DiffUtil.ItemCallback<User>() {
            override fun areItemsTheSame(oldItem: User, newItem: User): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: User, newItem: User): Boolean {
                return oldItem == newItem
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        return UserViewHolder(
            UserItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        getItem(position).let {
            with(holder.binding) {
                nameTv.text = it.name
                emailTv.text = it.email
                phoneTv.text = it.phone
                ageTv.text = "${it.age} years old"
                editBtn.setOnClickListener { _ ->
                    listener.userEditListener(it)
                }
                removeBtn.setOnClickListener { _ ->
                    listener.userRemoveListener(it)
                }
            }
            holder.itemView.setOnClickListener { _ ->
                listener.userListener(it)
            }
        }
    }
}