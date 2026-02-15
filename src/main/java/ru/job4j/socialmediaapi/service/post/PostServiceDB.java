package ru.job4j.socialmediaapi.service.post;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.job4j.socialmediaapi.model.Post;
import ru.job4j.socialmediaapi.repository.post.PostRepository;
import ru.job4j.socialmediaapi.service.picture.PictureService;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class PostServiceDB implements PostService {

    private final PostRepository postRepository;

    private final PictureService pictureService;

    @Override
    @Transactional
    public void createPost(Post post) {
        post.getPicture().forEach(pictureService::savePicture);
        postRepository.save(post);

    }

    @Override
    @Transactional
    public boolean deletePostById(Long postId) {
        return postRepository.deletePostById(postId) > 0L;
    }

    @Override
    @Transactional
    public Post updatePost(Post post) {
        var postUpdated = new Post();
        postUpdated.setTitle(post.getTitle());
        postUpdated.setCreated(post.getCreated());
        postUpdated.setPicture(post.getPicture());

        return postRepository.save(postUpdated);
    }

    @Override
    @Transactional
    public Post savePost(Post post) {
        if (!post.getPicture().isEmpty()) {
            post.getPicture().forEach(pictureService::savePicture);
            post.getPicture().forEach(p -> p.setPost(post));
        }
        return postRepository.save(post);
    }

    @Override
    public Optional<Post> getPostById(Long postId) {
        return postRepository.findById(postId);
    }

    @Override
    public List<Post> getAllPostsByUserId(Long id) {
        return postRepository.findByUserId(id);
    }

}
